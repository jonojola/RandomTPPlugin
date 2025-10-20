package org.jonojola.randomTPPlugin.Commands;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jonojola.randomTPPlugin.TeleportUtils;

import java.util.Random;

public class RandomTPCommand implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender commandSender, Command command, String s, String[] strings) {

        if (commandSender instanceof Player p){

            if (strings.length == 0){

                p.teleport(TeleportUtils.getRandomLocation(p));
                p.sendMessage(ChatColor.GREEN + "你被传送到了 " + ChatColor.YELLOW + p.getLocation().getX() + " " + p.getLocation().getY() + " " + p.getLocation().getZ());

            } else if (strings.length == 1) {

                Player target = Bukkit.getPlayer(strings[0]);
                target.teleport(TeleportUtils.getRandomLocation(target));
                target.sendMessage(ChatColor.GREEN + "你被随机传送到了 " + ChatColor.YELLOW + target.getLocation().getX() + " " + target.getLocation().getY() + " " + target.getLocation().getZ());

            }

        }

        return true;
    }
}
