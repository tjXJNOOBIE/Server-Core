package info.techwizmatt.ServerCore.Commands;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import info.techwizmatt.ServerCore.extra.Ping;
import net.md_5.bungee.api.ChatColor;
import net.md_5.bungee.api.chat.ClickEvent;
import net.md_5.bungee.api.chat.ComponentBuilder;
import net.md_5.bungee.api.chat.HoverEvent;
import net.md_5.bungee.api.chat.TextComponent;

public class PingCommand implements CommandExecutor{

	@Override
	public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {

		if(sender instanceof Player	){
			
			Player user = (Player) sender;
			
			int PlayerPing = Ping.getPing(user);
			int color = 0;
			
			String PingColor = "";
		
			String[] ColorLevels = {"" + ChatColor.DARK_GREEN,"" + ChatColor.GREEN,"" + ChatColor.GOLD,"" + ChatColor.RED,"" + ChatColor.DARK_RED};
			
			color = (int) Math.floor(PlayerPing / 100);
			
			if(color >= 4){
				color = 4;
			}
			
			PingColor = ColorLevels[color] + PlayerPing;
			
			
			TextComponent message = new TextComponent(ChatColor.GOLD + "Current Ping: " + ChatColor.BOLD + "" + PingColor + "");
			message.setClickEvent( new ClickEvent( ClickEvent.Action.OPEN_URL, "") );
			message.setHoverEvent( new HoverEvent( HoverEvent.Action.SHOW_TEXT, new ComponentBuilder("Link -> Learn how you can improve your Ping!").create() ) );
			user.spigot().sendMessage(message);
			
			
			
			return true;
			
		}
		
		return false;
	}

}
