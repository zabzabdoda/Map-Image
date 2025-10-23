package com.zabzabdoda.map;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.map.MapView;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.scheduler.BukkitTask;

import java.awt.*;
import java.awt.image.BufferedImage;

public class Screenshots {

    private Plugin plugin;
    private BukkitTask bukkitTask;
    private BufferedImage currentFrame;

    public Screenshots(Plugin plugin){
        this.plugin = plugin;
    }

    public void startScreenshots(){
        bukkitTask = new BukkitRunnable() {
            @Override
            public void run() {
                try {
                    long time = System.currentTimeMillis();
                    GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
                    GraphicsDevice[] screens = ge.getScreenDevices();

                    // Select the second monitor (index 1, as index 0 is the primary monitor)
                    GraphicsDevice secondMonitor = screens[2];
                    Rectangle screenBounds = secondMonitor.getDefaultConfiguration().getBounds();

                    // Create a Robot instance
                    Robot robot = new Robot();

                    // Capture the screen as a BufferedImage
                    currentFrame = robot.createScreenCapture(screenBounds);
                } catch (AWTException e) {
                    throw new RuntimeException(e);
                }
            }
        }.runTaskTimerAsynchronously(plugin,20,5);

    }


    public BufferedImage getCurrentFrame(){
        return currentFrame;
    }

    public void cancel(){
        bukkitTask.cancel();
    }

}
