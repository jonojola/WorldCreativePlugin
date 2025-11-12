package org.jonojola.worldCreativePlugin.Commands;

import org.bukkit.ChatColor;
import org.bukkit.World;
import org.bukkit.WorldCreator;
import org.bukkit.WorldType;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.jonojola.worldCreativePlugin.Files.WorldsConfig;

import java.util.List;

public class WorldCreateCommand implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender commandSender, Command command, String s, String[] strings) {

        if (commandSender instanceof Player p){

            if (p.hasPermission("worldcreative.create")){

                if (strings.length != 2){
                    p.sendMessage(ChatColor.RED + "Please enter a world name and a world type /createworl <type> <name>");
                    return true;
                }

                for (World world : p.getServer().getWorlds()){

                    if (world.getName().equals(strings[1])){

                        p.sendMessage(ChatColor.RED + "A world with that name already exists!");
                        return true;

                    }

                }

                WorldCreator creator = new WorldCreator(strings[1]);

                switch (strings[0]){

                    case "normal":
                        creator.environment(World.Environment.NORMAL);
                        break;

                    case "nether":
                        creator.environment(World.Environment.NETHER);
                        break;

                    case "end":
                        creator.environment(World.Environment.THE_END);
                        break;

                    default:
                        p.sendMessage("Please enter a valid world type (normal, nether, end)");
                        return true;
                }

                creator.type(WorldType.NORMAL);
                World newWorld = creator.createWorld();

                if (newWorld != null) {
                    // 设置世界自动保存
                    newWorld.setAutoSave(true);
                    newWorld.save();

                    // 将世界添加到配置文件
                    saveWorldToConfig(strings[1]);

                    p.sendMessage(ChatColor.GREEN + "World " + newWorld.getName() + " has been created!");
                    p.sendMessage(ChatColor.GREEN + "world name: " + newWorld.getName());
                    p.sendMessage(ChatColor.GREEN + "world type: " + newWorld.getEnvironment());
                } else {
                    p.sendMessage(ChatColor.RED + "Failed to create world!");
                }

            }

        }

        return true;

    }

    private void saveWorldToConfig(String worldName) {

        FileConfiguration config = WorldsConfig.get();

        // 获取现有的世界列表
        List<String> worlds = config.getStringList("worlds");

        // 如果世界不在列表中，则添加
        if (!worlds.contains(worldName)) {
            worlds.add(worldName);
            config.set("worlds", worlds);
            WorldsConfig.save();
        }
    }

}
