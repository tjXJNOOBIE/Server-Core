package info.techwizmatt.ServerCore.Commands;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import net.md_5.bungee.api.ChatColor;

public class WTP implements CommandExecutor{

	@Override
	public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
		if(sender instanceof Player){
			Player user = (Player) sender;
			if(user.isOp()){
				if(cmd.getName().equalsIgnoreCase("wtp")){
					if(args.length >= 1){
						World TeleportWorld = Bukkit.getWorld(args[0]);
						if(TeleportWorld == null){
							user.sendMessage(ChatColor.RED + "Invalid World Name: " + args[0]);
							return false;
						}
						Location spawnPoint = TeleportWorld.getSpawnLocation();
						user.teleport(spawnPoint);
						return true;
					}
				user.sendMessage(ChatColor.RED + "Invalid Arguments: /wtp WorldName");
				return false;
				}
				return false;
			}
			user.sendMessage(ChatColor.RED + "Sorry, You do not have Permission to use this command.");
			return false;
		}
		sender.sendMessage("Console cannot use this command.");
		return false;
	}

}
