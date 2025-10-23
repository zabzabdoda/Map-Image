package com.zabzabdoda.map;

import javax.imageio.ImageIO;
import javax.imageio.ImageReader;
import javax.imageio.stream.ImageInputStream;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.nio.file.Path;

public class Util {

    public static BufferedImage loadShrek(Path path){
        try {
            Image temp = ImageIO.read(new File(path.toFile(), "shrek.png"));
            return resizeImage(temp);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static BufferedImage[] loadGIF(Path path) {
        try {
            File gifFile = new File(path.toFile(), "shrek.gif");
            ImageReader reader = ImageIO.getImageReadersByFormatName("gif").next();
            try (ImageInputStream inputStream = ImageIO.createImageInputStream(gifFile)) {
                reader.setInput(inputStream);

                int frameCount = reader.getNumImages(true);
                BufferedImage[] frames = new BufferedImage[frameCount];

                BufferedImage firstFrame = reader.read(0);
                frames[0] = resizeImage(firstFrame);

                BufferedImage previousFrame = firstFrame;

                for (int i = 1; i < frameCount; i++) {
                    BufferedImage currentFrame = reader.read(i);

                    BufferedImage newFrame = new BufferedImage(
                            previousFrame.getWidth(),
                            previousFrame.getHeight(),
                            BufferedImage.TYPE_INT_ARGB
                    );

                    Graphics2D g = newFrame.createGraphics();
                    g.drawImage(previousFrame, 0, 0, null);

                    g.drawImage(currentFrame, 0, 0, null);
                    g.dispose();

                    frames[i] = resizeImage(newFrame);
                    previousFrame = newFrame;
                }

                return frames;
            } finally {
                reader.dispose();
            }
        } catch (IOException e) {
            throw new RuntimeException("Error loading GIF", e);
        }
    }

    public static BufferedImage resizeImage(Image image){
        BufferedImage shrekImage = new BufferedImage(128, 128, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = shrekImage.createGraphics();
        g.drawImage(image.getScaledInstance(128,128,Image.SCALE_AREA_AVERAGING),0,0,128,128,null);
        g.dispose();
        return shrekImage;
    }

    // 1920 1080
    // 15 tiles wide 8 tiles high
    public static BufferedImage getTile(BufferedImage frame, int x, int y) {
        int w = 128;
        int h = 128;
            if(y*128+128 > frame.getHeight()){
                h = frame.getHeight() - y*128;
            }
            if(y*128+128 > frame.getWidth()){
                w = frame.getWidth() - y*128;
            }

            return frame.getSubimage(x * 128, y * 128, w, h);
    }

    /*
{
    "type": "gif",
    "data": "google.com"
}
    */
    public static String getJSON(MapType type, String data) {
        return String.format("{\n" +
                "    \"type\": \"%s\",\n" +
                "    \"data\": \"%s\"\n" +
                "}", type.toString().toLowerCase(), data);
    }

}
