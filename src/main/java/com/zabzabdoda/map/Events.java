package com.zabzabdoda.map;

import io.papermc.paper.event.player.AsyncChatEvent;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryOpenEvent;
import org.bukkit.event.player.PlayerAttemptPickupItemEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.MapMeta;
import org.bukkit.map.MapView;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;

public class Events implements Listener {

    private HashSet<Integer> renderedMaps;

    public Events(){
        renderedMaps = new HashSet<>();
    }

    @EventHandler
    public void onPlayerChat(AsyncChatEvent event){
        Player player = event.getPlayer();
        if(player.getInventory().getItemInMainHand().getType().equals(Material.FILLED_MAP)){
             if(event.originalMessage().toString().contains("shrek")){
                 ItemStack mapItem = player.getInventory().getItemInMainHand();
                 MapMeta meta = (MapMeta) mapItem.getItemMeta();
                 meta.getMapView().getRenderers().clear();
                 int num = Integer.parseInt(event.originalMessage().toString().substring(19));
                 meta.getMapView().addRenderer(new ShrekRenderer(num));

            }else if(event.originalMessage().toString().contains("gif")) {
                 ItemStack mapItem = player.getInventory().getItemInMainHand();
                 MapMeta meta = (MapMeta) mapItem.getItemMeta();
                 meta.getMapView().getRenderers().clear();
                 meta.getMapView().addRenderer(new AnimatedMapRenderer(Map.shrekGIF));

             }
        }
    }

    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event) {
        Map.getMapHandler().showPlayerMaps(event.getPlayer());
        if (event.getPlayer().getInventory().contains(Material.FILLED_MAP)) {
            refreshMap(Arrays.asList(event.getPlayer().getInventory().getContents()));
        }
    }


    @EventHandler
    public void onOpenInventory(InventoryOpenEvent event){
        if(event.getInventory().contains(Material.FILLED_MAP)){
            refreshMap(new ArrayList<>(event.getInventory().all(Material.FILLED_MAP).values()));
        }
    }

    @EventHandler
    public void onPlayerPickup(PlayerAttemptPickupItemEvent event){
        if(event.getItem().getItemStack().getType().equals(Material.FILLED_MAP)){
            refreshMap(List.of(event.getItem().getItemStack()));
        }
    }

    private void refreshMap(List<ItemStack> possibleMaps){
        possibleMaps.forEach((itemStack) -> {
            if(itemStack != null && itemStack.getType().equals(Material.FILLED_MAP)){
                String s = itemStack.getItemMeta().getPersistentDataContainer().get(Keys.CUSTOM_MAP,PersistentDataType.STRING);
                if(s != null && !renderedMaps.contains(((MapMeta)itemStack.getItemMeta()).getMapId())){
                    BukkitRunnable br = new BukkitRunnable() {
                        @Override
                        public void run() {
                            MapView mv = MapHandler.parseJSON(s);
                            MapMeta meta = (MapMeta)itemStack.getItemMeta();
                            meta.setMapView(mv);
                            itemStack.setItemMeta(meta);
                        }
                    };
                    br.runTaskAsynchronously(Map.instance);
                    renderedMaps.add(((MapMeta) itemStack.getItemMeta()).getMapId());
                }
            }
        });
    }

}
