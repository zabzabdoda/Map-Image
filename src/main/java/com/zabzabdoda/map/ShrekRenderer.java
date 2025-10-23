package com.zabzabdoda.map;

import org.bukkit.entity.Player;
import org.bukkit.map.MapCanvas;
import org.bukkit.map.MapRenderer;
import org.bukkit.map.MapView;
import org.jetbrains.annotations.NotNull;

public class ShrekRenderer extends MapRenderer {

    private boolean rendered = false;
    private int num;

    public ShrekRenderer(int num){
        this.num = num;
    }

    @Override
    public void render(@NotNull MapView mapView, @NotNull MapCanvas mapCanvas, @NotNull Player player) {
        if(rendered){
            return;
        }
        mapCanvas.drawImage(0,0,Map.shrekGIF[num]);
        System.out.println("Drew Map");
        rendered = true;
    }
}
