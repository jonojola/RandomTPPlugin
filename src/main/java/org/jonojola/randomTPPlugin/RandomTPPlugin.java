package org.jonojola.randomTPPlugin;

import org.bukkit.command.CommandExecutor;
import org.bukkit.plugin.java.JavaPlugin;
import org.jonojola.randomTPPlugin.Commands.RandomTPCommand;

public final class RandomTPPlugin extends JavaPlugin {

    @Override
    public void onEnable() {
        // Plugin startup logic

        TeleportUtils utils = new TeleportUtils(this);

        getCommand("randomtp").setExecutor(new RandomTPCommand());

    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }
}
