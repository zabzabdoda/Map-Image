package com.zabzabdoda.map;

import org.bukkit.entity.Player;
import org.bukkit.map.MapCanvas;
import org.bukkit.map.MapRenderer;
import org.bukkit.map.MapView;
import org.jetbrains.annotations.NotNull;

import java.awt.image.BufferedImage;

public class AnimatedMapRenderer extends MapRenderer {

    private BufferedImage[] frames;
    private int currentFrame = 0;
    private long lastUpdate = 0;
    private final long frameDelay = 500;

    public AnimatedMapRenderer(BufferedImage[] frames){
        this.frames = frames;
    }

    @Override
    public void render(@NotNull MapView mapView, @NotNull MapCanvas mapCanvas, @NotNull Player player) {
        long now = System.currentTimeMillis();
        if(now - lastUpdate > frameDelay){
            mapCanvas.drawImage(0,0,frames[currentFrame]);
            currentFrame = (currentFrame + 1) % frames.length;
            lastUpdate = now;
        }
    }
}
