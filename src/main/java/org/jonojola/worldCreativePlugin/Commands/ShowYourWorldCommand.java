package org.jonojola.worldCreativePlugin.Commands;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class ShowYourWorldCommand implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender commandSender, Command command, String s, String[] strings) {

        if (commandSender instanceof Player p){

            if (p.hasPermission("worldcreative.showyourworld")){

                if (strings.length == 0){

                    String worldName = p.getWorld().getName();
                    String worldType = p.getWorld().getWorldType().getName();
                    p.sendMessage(ChatColor.GREEN + "You are in the world: " + ChatColor.YELLOW + worldName + ChatColor.GREEN + " of type: " + ChatColor.YELLOW + worldType);

                } else if (strings.length == 1) {

                    String playerName = strings[0];
                    Player target = Bukkit.getPlayer(playerName);
                    if (target == null){
                        p.sendMessage("Player not found usage:/<showyourworld> or /<showyourworld> <player>");
                    }else {

                        String worldName = target.getWorld().getName();
                        String worldType = target.getWorld().getWorldType().getName();
                        p.sendMessage(ChatColor.GREEN + "Player " + ChatColor.BLUE + playerName + ChatColor.GREEN + " is in the world: " + ChatColor.YELLOW + worldName + ChatColor.GREEN + " of type: " + ChatColor.YELLOW + worldType);
                    }


                }

            }

        }

        return true;
    }
}
