package org.jonojola.worldCreativePlugin;

import org.bukkit.plugin.java.JavaPlugin;
import org.jonojola.worldCreativePlugin.Commands.*;

public final class WorldCreativePlugin extends JavaPlugin {

    @Override
    public void onEnable() {
        // Plugin startup logic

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
