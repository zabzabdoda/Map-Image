package com.zabzabdoda.map;

import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.java.JavaPlugin;

import java.awt.image.BufferedImage;

public final class Map extends JavaPlugin {

    public static BufferedImage shrekImage;
    public static BufferedImage[] shrekGIF;
    private static Screenshots screenshots;
    public static Plugin instance;
    private static MapHandler mapHandler;

    @Override
    public void onEnable() {
        instance = this;
        loadImages();

        screenshots = new Screenshots(this);
        screenshots.startScreenshots();

        mapHandler = new MapHandler();

        getServer().getPluginManager().registerEvents(new Events(), this);
        getCommand("shrek").setExecutor(new ShrekCommand());

    }

    @Override
    public void onDisable() {
        screenshots.cancel();
    }

    private void loadImages(){
        this.shrekImage = Util.loadShrek(getDataPath());
        this.shrekGIF = Util.loadGIF(getDataPath());
    }

    public static BufferedImage getCurrentVideoFrame(){
        return screenshots.getCurrentFrame();
    }

    public static MapHandler getMapHandler(){
        return mapHandler;
    }


}
