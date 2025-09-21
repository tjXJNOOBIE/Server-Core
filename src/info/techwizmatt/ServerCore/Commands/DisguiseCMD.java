package info.techwizmatt.ServerCore.Commands;

import info.techwizmatt.ServerCore.API.Disguise;
import info.techwizmatt.ServerCore.Main;
import info.techwizmatt.ServerCore.Rank.Rank;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.sql.SQLException;
import java.util.logging.Level;

public class DisguiseCMD implements CommandExecutor{
	
	public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
	Player player = (Player) sender;
	String playeruuid = player.getUniqueId().toString();
	if(Rank.getRankLevel(player) ==5){
		sender.sendMessage(Main.ShortName+"Upgrade to access disguising.");

		return true;
	}
	if(Rank.getRankLevel(player)==6){
		sender.sendMessage(Main.ShortName+"Upgrade to access disguising.");
		return true;
	}
	if(Rank.getRankLevel(player) >= 2 && !Disguise.isDisguised(player) ) {
		Bukkit.getLogger().log(Level.WARNING,"test");
		Disguise.setDisguised(1,playeruuid);
		try {
			Disguise.setDisguiseName(player, playeruuid);
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return true;
	}
	if(Disguise.isDisguised(player)) {
		sender.sendMessage(Main.ShortName + ChatColor.RED+"You are already disguised." );
		return true;
	}
		return false; 
	}

}



