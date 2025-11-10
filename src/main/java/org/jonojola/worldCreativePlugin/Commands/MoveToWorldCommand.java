package org.jonojola.worldCreativePlugin.Commands;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.World;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class MoveToWorldCommand implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender commandSender, Command command, String s, String[] strings) {

        if (commandSender instanceof Player p){

            if (p.hasPermission("worldcreative.move")){

                if (strings.length == 1){

                    World targetWorld = Bukkit.getWorld(strings[0]);
                    if (targetWorld != null) {
                        p.teleport(targetWorld.getSpawnLocation());
                    }else {
                        p.sendMessage(ChatColor.RED + "世界不存在,使用方法为: /move <worldname> or /move <worldname> <player>");
                    }

                }else if (strings.length == 2){

                    World targetWorld = Bukkit.getWorld(strings[0]);
                    Player target = Bukkit.getPlayer(strings[1]);
                    if (targetWorld != null && target != null){
                        target.teleport(targetWorld.getSpawnLocation());
                    }else {
                        p.sendMessage(ChatColor.RED + "世界或玩家不存在,使用方法为: /move <worldname> or /move <worldname> <player>");
                    }

                }else {
                    p.sendMessage(ChatColor.RED + "使用方法为: /move <worldname> or /move <worldname> <player>");
                }

            }

        }

        return true;
    }
}
