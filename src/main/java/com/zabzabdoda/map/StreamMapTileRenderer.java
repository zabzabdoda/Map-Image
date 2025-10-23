package com.zabzabdoda.map;

import org.bukkit.entity.Player;
import org.bukkit.map.MapCanvas;
import org.bukkit.map.MapRenderer;
import org.bukkit.map.MapView;
import org.jetbrains.annotations.NotNull;

import java.awt.*;
import java.awt.image.BufferedImage;

public class StreamMapTileRenderer extends MapRenderer {
    private boolean rendered = false;
    private int x, y;
    private long lastUpdate = 0;
    private final long frameDelay = 500;

    public StreamMapTileRenderer(int x, int y){
        this.x = x;
        this.y = y;
    }

    @Override
    public void render(@NotNull MapView mapView, @NotNull MapCanvas mapCanvas, @NotNull Player player) {
        long now = System.currentTimeMillis();
        if (now - lastUpdate > frameDelay) {
            BufferedImage frame = Map.getCurrentVideoFrame();
            //System.out.println("Rerender: "+now);
            if (frame != null) {
                mapCanvas.drawImage(0, 0, Util.getTile(frame, x, y));
                if (!rendered) {
                    rendered = true;
                }
            }
        }
    }
}
