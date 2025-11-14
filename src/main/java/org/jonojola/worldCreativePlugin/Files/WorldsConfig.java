package org.jonojola.worldCreativePlugin.Files;

import org.bukkit.Bukkit;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;
import java.io.IOException;

public class WorldsConfig {

    private static File file;
    private static FileConfiguration worldsFile;

    public static void setup(){

        file = new File(Bukkit.getServer().getPluginManager().getPlugin("WorldCreativePlugin").getDataFolder(), "worldConfig.yml");

        if (!file.exists()){

            try {
                file.createNewFile();
            } catch (IOException e) {

            }

        }

        worldsFile = YamlConfiguration.loadConfiguration(file);

    }

    public static FileConfiguration get(){

        return worldsFile;

    }

    public static void save(){

        try {
            worldsFile.save(file);
        } catch (IOException e) {
            System.out.println("Couldn't save file");
        }

    }

    public static void reload(){

        worldsFile = YamlConfiguration.loadConfiguration(file);

    }

}
