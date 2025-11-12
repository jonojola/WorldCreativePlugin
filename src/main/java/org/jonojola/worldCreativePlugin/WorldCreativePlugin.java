package org.jonojola.worldCreativePlugin;

import org.bukkit.plugin.java.JavaPlugin;
import org.jonojola.worldCreativePlugin.Commands.*;
import org.jonojola.worldCreativePlugin.Files.WorldsConfig;
import org.jonojola.worldCreativePlugin.Managers.WorldManager;

public final class WorldCreativePlugin extends JavaPlugin {

    @Override
    public void onEnable() {
        // Plugin startup logic

        WorldsConfig.setup();
        WorldsConfig.get().options().copyDefaults(true);
        WorldsConfig.save();

        WorldManager.loadWorldsFromConfig();

        getCommand("worldcreate").setExecutor(new WorldCreateCommand());
        getCommand("moveworld").setExecutor(new MoveToWorldCommand());
        getCommand("showworlds").setExecutor(new ShowWorldsListCommands());
        getCommand("worldremove").setExecutor(new WorldRemoveCommand());
        getCommand("showyourworld").setExecutor(new ShowYourWorldCommand());

    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }
}
