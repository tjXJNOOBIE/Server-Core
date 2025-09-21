package info.techwizmatt.ServerCore.Commands;

import info.techwizmatt.ServerCore.API.SilentJoin;
import info.techwizmatt.ServerCore.Main;

import info.techwizmatt.ServerCore.Rank.Rank;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.sql.SQLException;

public class SilentJoinCMD implements CommandExecutor{


    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage(Main.ShortName + "You are not a player");
            return false;
        }
        Player player = (Player) sender;
        String playeruuid = player.getUniqueId().toString();
        if(Rank.getRankLevel(player)==1) {
            sender.sendMessage(Main.FullName +  ChatColor.RED +"You don't have permission to perform this command.");
            return true;
        }
        if(Rank.getRankLevel(player) ==5){
            sender.sendMessage(Main.FullName+"Upgrade to access disguising.");

            return true;
        }
        if(Rank.getRankLevel(player)==6){
            sender.sendMessage(Main.FullName+"Upgrade to access disguising.");
            return true;
        }
        if(args.length == 0 && Rank.getRankLevel(player)>=2) {
            if (SilentJoin.canSilentJoin(playeruuid) == true) {
                try {
                    SilentJoin.setSilentJoin(0,playeruuid);
                } catch (SQLException e) {
                    e.printStackTrace();
                }
                player.sendMessage(Main.FullName + "You have toggled off silent join");
                return true;
            }
            if(SilentJoin.canSilentJoin(playeruuid) == false)
                try {
                    SilentJoin.setSilentJoin(1,playeruuid);
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            player.sendMessage(Main.FullName + "You have toggled on silent join");
            return true;
        }

        if(args.length > 0) {
            sender.sendMessage(Main.ShortName+ChatColor.RED + "Too many arguments!");
            return true;
        }




        return true;
    }

}


