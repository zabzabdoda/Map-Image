package com.zabzabdoda.map;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.BlockFace;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.GlowItemFrame;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.MapMeta;
import org.bukkit.map.MapView;
import org.bukkit.persistence.PersistentDataType;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;

public class ShrekCommand implements CommandExecutor {

    public static ArrayList<MapView> mapViews = new ArrayList<>();

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage("This command can only be used by players!");
            return true;
        }

        Player player = (Player) sender;
        ItemStack itemInHand = player.getInventory().getItemInMainHand();

        if (itemInHand.getType() != Material.FILLED_MAP) {
            player.sendMessage("You must be holding a filled map!");
            return true;
        }

        if (args.length == 0) {
            player.sendMessage("Usage: /shrek <frame_number|gif>");
            return true;
        }

        MapMeta meta = (MapMeta) itemInHand.getItemMeta();
        if (meta == null) return true;

        meta.getMapView().getRenderers().clear();
        if (args[0].equalsIgnoreCase("wall")) {
            try {
                createMapWall(player, 15, 9);
                return true;
            } catch (NumberFormatException e) {
                player.sendMessage("§cInvalid rows/columns. Please use positive numbers.");
                return true;
            }
        }else if (args[0].equalsIgnoreCase("gif")) {
            meta.getMapView().addRenderer(new AnimatedMapRenderer(Map.shrekGIF));
            player.sendMessage("§aSet map to show Shrek GIF animation!");
        }else if (args[0].equalsIgnoreCase("get")) {
            String msg = meta.getPersistentDataContainer().get(Keys.CUSTOM_MAP, PersistentDataType.STRING);
            player.sendMessage(msg);
        }else if (args[0].equalsIgnoreCase("image")) {
            if(args.length == 2){
                meta.getPersistentDataContainer().set(Keys.CUSTOM_MAP,PersistentDataType.STRING,Util.getJSON(MapType.STATIC,args[1]));
                meta.getMapView().addRenderer(new ImageMapRenderer(MapHandler.getImageFromURL(args[1])));
                player.sendMessage("§aSet map to show an image!");
            }
        }else {
            try {
                int frameNumber = Integer.parseInt(args[0]);
                if (frameNumber < 0 || frameNumber >= Map.shrekGIF.length) {
                    player.sendMessage("§cInvalid frame number! Must be between 0 and " + (Map.shrekGIF.length - 1));
                    return true;
                }
                meta.getMapView().addRenderer(new ShrekRenderer(frameNumber));
                player.sendMessage("§aSet map to show Shrek frame #" + frameNumber);
            } catch (NumberFormatException e) {
                player.sendMessage("§cInvalid argument. Use a number or 'gif'");
                return true;
            }
        }

        itemInHand.setItemMeta(meta);
        return true;
    }

    private void createMapWall(Player player, int rows, int cols) {
        player.sendMessage("§aCreating a wall of " + (rows * cols) + " maps (" + rows + "x" + cols + ")");
        Location loc = player.getLocation();
        for(int i = 0; i < rows; i++){
            for(int j = 0; j < cols; j++){
                Location tempLoc = loc.getBlock().getLocation();
                tempLoc.add(rows - 1 - i, cols - 1 - j, 0);
                MapView mv = Bukkit.createMap(Bukkit.getWorlds().get(0));
                mv.getRenderers().clear();
                mv.addRenderer(new StreamMapTileRenderer(i,j));
                mapViews.add(mv);
                GlowItemFrame frame = (GlowItemFrame)Bukkit.getWorlds().getFirst().spawnEntity(tempLoc, EntityType.GLOW_ITEM_FRAME);
                ItemStack map = new ItemStack(Material.FILLED_MAP);
                MapMeta meta = (MapMeta)map.getItemMeta();
                meta.getPersistentDataContainer().set(Keys.CUSTOM_MAP, PersistentDataType.STRING,Util.getJSON(MapType.STREAM,i+","+j));
                meta.setMapView(mv);
                map.setItemMeta(meta);
                frame.setItem(map);
                frame.setFixed(true);
                frame.setFacingDirection(BlockFace.NORTH);
            }
        }
    }

}
