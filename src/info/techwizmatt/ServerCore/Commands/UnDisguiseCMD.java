package info.techwizmatt.ServerCore.Commands;

import info.techwizmatt.ServerCore.API.Disguise;
import info.techwizmatt.ServerCore.Main;
import info.techwizmatt.ServerCore.Rank.Rank;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.sql.SQLException;

public class UnDisguiseCMD implements CommandExecutor {

	public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
	Player player = (Player) sender;
	String playeruuid = player.getUniqueId().toString();
		if(Rank.getRankLevel(player) ==5){
			sender.sendMessage(Main.ShortName+"Upgrade to Sonder @ store.sonder.netowrk to access disguising.");

			return true;
		}
		if(Rank.getRankLevel(player)==6){
			sender.sendMessage(Main.ShortName+"Upgrade to Sonder @ store.sonder.netowrk to access disguising.");
			return true;
		}
	if(Rank.getRankLevel(player) >= 2 && Disguise.isDisguised(player)) {
		try {
			Disguise.setDisguised(0,playeruuid);

			Disguise.removeDisguiseName(player, playeruuid);
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return true;
	}

	if(Rank.getRankLevel(player) <= 2 && !Disguise.isDisguised(player)) {
		sender.sendMessage(Main.ShortName + "You are not disguised");

	}
		return false; 
	}

}



