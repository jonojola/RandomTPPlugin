package org.jonojola.randomTPPlugin;

import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;

import java.util.HashSet;
import java.util.Random;

public class TeleportUtils {

    private static RandomTPPlugin plugin;

    public TeleportUtils(RandomTPPlugin plugin) {
        TeleportUtils.plugin = plugin;
    }

    public static HashSet<Material> unsafeBlocks = new HashSet<>();

    static {
        unsafeBlocks.add(Material.LAVA);
        unsafeBlocks.add(Material.FIRE);
        unsafeBlocks.add(Material.LAVA_BUCKET);
        unsafeBlocks.add(Material.LAVA_CAULDRON);
//        unsafeBlocks.add(Material.SAND);
//        unsafeBlocks.add(Material.GRASS_BLOCK);
//        unsafeBlocks.add(Material.WATER);
    }




    public static Location getRandomLocation(Player p){

        Random random = new Random();

        final int start = plugin.getConfig().getInt("teleport-range-start", 0);
        final int end = plugin.getConfig().getInt("teleport-range-end", 1000);

        int x = random.nextInt(start, end);
        int y = 150;
        int z = random.nextInt(start, end);

        Location randomLocation = new Location(p.getWorld(), x, y, z);
        y = randomLocation.getWorld().getHighestBlockYAt(randomLocation);
        randomLocation.setY(y);

        if (!isSafe(randomLocation)){

            randomLocation = getRandomLocation(p);

        }

        randomLocation.setY(y + 2);

        return randomLocation;
    }

    public static Boolean isSafe(Location location){

        int x = location.getBlockX();
        int y = location.getBlockY();
        int z = location.getBlockZ();

        Block block = location.getWorld().getBlockAt(x, y, z);
        Block below = location.getWorld().getBlockAt(x, y - 1, z);
        Block above = location.getWorld().getBlockAt(x, y + 1, z);

        return !(unsafeBlocks.contains(below.getType()) && block.getType().isSolid() && above.getType().isSolid()); //|| block.getType().isSolid() || above.getType().isSolid());

    }

}
