package org.jonojola.worldCreativePlugin.Managers;

import org.bukkit.Bukkit;
import org.bukkit.World;
import org.bukkit.WorldCreator;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.jonojola.worldCreativePlugin.Files.WorldsConfig;
import org.jonojola.worldCreativePlugin.WorldCreativePlugin;

import java.io.File;
import java.io.IOException;
import java.util.List;

import static org.bukkit.Bukkit.getLogger;
import static org.bukkit.Bukkit.getServer;

public class WorldManager {

    public static void loadWorldsFromConfig() {

        FileConfiguration config = WorldsConfig.get();
        List<String> worlds = config.getStringList("worlds");

        for (String worldName : worlds) {
            // 检查世界是否已经加载
            if (getServer().getWorld(worldName) == null) {
                // 使用Bukkit的世界文件夹路径
                File worldFolder = new File(Bukkit.getWorldContainer(), worldName);
                if (worldFolder.exists()) {
                    try {
                        WorldCreator creator = new WorldCreator(worldName);
                        World world = creator.createWorld();
                        if (world != null) {
                            getLogger().info("成功加载世界: " + worldName);
                        } else {
                            getLogger().warning("无法加载世界: " + worldName);
                        }
                    } catch (Exception e) {
                        getLogger().warning("加载世界时出错: " + worldName + " - " + e.getMessage());
                    }
                } else {
                    getLogger().warning("世界文件夹不存在: " + worldName);
                }
            }
        }
    }
}