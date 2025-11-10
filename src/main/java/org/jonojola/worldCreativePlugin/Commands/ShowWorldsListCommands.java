package org.jonojola.worldCreativePlugin.Commands;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.World;
import org.bukkit.WorldType;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class ShowWorldsListCommands implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender commandSender, Command command, String s, String[] strings) {

        if (commandSender instanceof Player p){

            if (p.hasPermission("worldcreative.show")){

                for (World world : Bukkit.getWorlds()) {

                    String worldName = world.getName();
                    World.Environment environment = world.getEnvironment();
                    WorldType worldType = world.getWorldType();

                    p.sendMessage(ChatColor.GREEN + "世界名称: " + ChatColor.YELLOW + worldName);
                    p.sendMessage(ChatColor.GREEN + "环境类型: " + ChatColor.YELLOW + environment.name());
                    p.sendMessage(ChatColor.GREEN + "世界类型: " + ChatColor.YELLOW + worldType.getName());
                    p.sendMessage(ChatColor.BLUE + "---");

                }

            }

        }

        return true;
    }
}
