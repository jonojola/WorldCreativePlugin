package org.jonojola.worldCreativePlugin.Commands;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.World;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.io.File;

public class WorldRemoveCommand implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender commandSender, Command command, String s, String[] strings) {

        if (commandSender instanceof Player p){

            if (p.hasPermission("worldcreative.remove")){

                if (strings.length == 1){

                    deleteWorld(p, strings[0]);

                }else {
                    p.sendMessage(ChatColor.RED + "用法: /worldremove <世界名称>");
                }

            }

        }

        return true;
    }


    private boolean deleteWorld(Player p, String worldName) {
        World world = Bukkit.getWorld(worldName);

        if (world == null) {
            p.sendMessage("§c世界 " + worldName + " 不存在或未加载！");
            return false;
        }

        // 1. 将所有玩家传送回主世界
        World mainWorld = Bukkit.getWorlds().get(0);
        for (Player player : world.getPlayers()) {
            player.teleport(mainWorld.getSpawnLocation());
            player.sendMessage(ChatColor.RED + "你已被传送出即将删除的世界");
        }

        // 2. 卸载世界
        if (!Bukkit.unloadWorld(worldName, false)) { // false = 不保存更改
            p.sendMessage("§c无法卸载世界 " + worldName);
            return false;
        }

        // 3. 删除世界文件夹
        File worldFolder = new File(Bukkit.getWorldContainer(), worldName);
        if (deleteWorldFolder(worldFolder)) {
            p.sendMessage("§a世界 " + worldName + " 删除成功！");
            return true;
        } else {
            p.sendMessage("§c删除世界文件夹失败！");
            return false;
        }
    }

    private boolean deleteWorldFolder(File folder) {
        if (folder.exists()) {
            File[] files = folder.listFiles();
            if (files != null) {
                for (File file : files) {
                    if (file.isDirectory()) {
                        deleteWorldFolder(file);
                    } else {
                        file.delete();
                    }
                }
            }
            return folder.delete();
        }
        return false;
    }
}
