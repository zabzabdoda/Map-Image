package com.zabzabdoda.map;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.ItemFrame;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.MapMeta;
import org.bukkit.map.MapView;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.net.URI;
import java.net.URL;
import java.util.Collection;
import java.util.HashSet;

public class MapHandler {

    private final HashSet<MapView> mapSet;

    public MapHandler(){
        mapSet = new HashSet<>();
        Collection<ItemFrame> itemFrames = Bukkit.getWorld("world").getEntitiesByClass(ItemFrame.class);

        for(ItemFrame itemframe : itemFrames){
            ItemStack item = itemframe.getItem();

            if(item.getType().equals(Material.FILLED_MAP)){
                MapMeta meta = (MapMeta)item.getItemMeta();
                PersistentDataContainer pdc = meta.getPersistentDataContainer();
                if(pdc.getKeys().contains(Keys.CUSTOM_MAP)){
                    String s = pdc.get(Keys.CUSTOM_MAP, PersistentDataType.STRING);
                    MapView mv = parseJSON(s);
                    meta.setMapView(mv);
                    item.setItemMeta(meta);
                    mapSet.add(mv);
                    itemframe.setItem(item);
                }
            }
        }
    }

    public void showPlayerMaps(Player player){
        mapSet.forEach(player::sendMap);
    }



    public static MapView parseJSON(String json){
        try {
            ObjectMapper mapper = new ObjectMapper();
            JsonNode node = mapper.readTree(json);
            return createMap(node.get("type").asText(), node.get("data").asText());
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }

    public static MapView createMap(String type, String data){
        MapView mv = Bukkit.createMap(Bukkit.getWorlds().getFirst());
        mv.getRenderers().clear();
        switch (type){
            case "static":
                mv.addRenderer(new ImageMapRenderer(getImageFromURL(data)));
                break;
            case "stream":
                String[] d = data.split(",");
                System.out.println("Added "+d[0]+","+d[1]);
                mv.addRenderer(new StreamMapTileRenderer(Integer.parseInt(d[0]),Integer.parseInt(d[1])));
                break;
            default:
                break;
        }
        return mv;
    }

    public static BufferedImage getImageFromURL(String url){
        try {
            URL u = URI.create(url).toURL();
            BufferedImage image = ImageIO.read(u);
            if(image != null){
                image = Util.resizeImage(image);
                return image;
            }
        }catch (IOException ex){
            ex.printStackTrace();
        }
        return Map.shrekImage;
    }

}
