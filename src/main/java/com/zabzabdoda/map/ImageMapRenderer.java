package com.zabzabdoda.map;

import org.bukkit.entity.Player;
import org.bukkit.map.MapCanvas;
import org.bukkit.map.MapRenderer;
import org.bukkit.map.MapView;
import org.jetbrains.annotations.NotNull;

import java.awt.image.BufferedImage;

public class ImageMapRenderer extends MapRenderer {

    private boolean rendered = false;
    private BufferedImage data;

    public ImageMapRenderer(BufferedImage data){
        this.data = data;
    }

    @Override
    public void initialize(@NotNull MapView map) {
        super.initialize(map);
    }

    @Override
    public void render(@NotNull MapView mapView, @NotNull MapCanvas mapCanvas, @NotNull Player player) {
        if(rendered){
            return;
        }
        mapCanvas.drawImage(0,0,data);
        rendered = true;
    }
}
