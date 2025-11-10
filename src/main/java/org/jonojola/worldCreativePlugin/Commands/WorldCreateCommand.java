package org.jonojola.worldCreativePlugin.Commands;

import org.bukkit.ChatColor;
import org.bukkit.World;
import org.bukkit.WorldCreator;
import org.bukkit.WorldType;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class WorldCreateCommand implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender commandSender, Command command, String s, String[] strings) {

        if (commandSender instanceof Player p){

            if (p.hasPermission("worldcreative.create")){

                if (strings.length != 2){
                    p.sendMessage(ChatColor.RED + "Please enter a world name and a world type /createworl <type> <name>");
                    return true;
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

                p.sendMessage(ChatColor.GREEN + "World " + newWorld.getName() + " has been created!");
                p.sendMessage(ChatColor.GREEN + "world name: " + newWorld.getName());
                p.sendMessage(ChatColor.GREEN + "world type: " + newWorld.getEnvironment());

            }

        }

        return true;

    }
}
