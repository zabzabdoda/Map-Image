package com.zabzabdoda.map;

import org.bukkit.entity.Player;
import org.bukkit.map.MapCanvas;
import org.bukkit.map.MapPalette;
import org.bukkit.map.MapRenderer;
import org.bukkit.map.MapView;
import org.jetbrains.annotations.NotNull;

import java.awt.*;

public class BlackMapRenderer extends MapRenderer {
    boolean rendered = false;


    @Override
    public void render(@NotNull MapView mapView, @NotNull MapCanvas mapCanvas, @NotNull Player player) {
        if(rendered){
            return;
        }
        for(int i = 0; i < 128; i++){
            for(int j = 0; j < 128; j++) {
                mapCanvas.setPixelColor(i, j, Color.BLACK);
            }
        }
        rendered = true;
    }
}
