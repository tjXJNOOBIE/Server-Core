package info.techwizmatt.ServerCore.Commands;

import java.io.File;
import java.util.LinkedList;
import java.util.List;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import info.techwizmatt.ServerCore.Rank.Rank;
import info.techwizmatt.ServerCore.extra.Config;
import info.techwizmatt.ServerCore.extra.ConfigSettings;
import net.md_5.bungee.api.ChatColor;

public class Settings implements CommandExecutor{

	@Override
	public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
		if(sender instanceof Player){
			Player user = (Player) sender;
			if(Rank.getRankLevel(user) >= Rank.ConvertRankNameToInt("Developer")){
				if(args.length >= 2){
					boolean setSetting = true;
					if(args[1].equalsIgnoreCase("false")){
						setSetting = false;
					}
					if(args[0].equalsIgnoreCase("antilag")){
						ConfigSettings.AntiLag(setSetting);
						user.sendMessage(ChatColor.GREEN + "Settings has been changed.");
						return true;
					}
					if(args[0].equalsIgnoreCase("spellcheck")){
						ConfigSettings.SpellCheck(setSetting);
						user.sendMessage(ChatColor.GREEN + "Settings has been changed.");
						return true;
					}
					if(args[0].equalsIgnoreCase("test")){
						
					}
					
					user.sendMessage(ChatColor.RED + "Unknown Setting. available settings: \"spellcheck\", \"antilag\" ");
					return true;
				}
				user.sendMessage(ChatColor.RED + "/settings <setting> <true:false>");
				return false;
			}
			user.sendMessage("Unknown command. Type \"/help\" for help.");
			return false;
		}
		
		sender.sendMessage("Please do this as a player for security reasons please... Thank you.");
		return false;
	}

}
