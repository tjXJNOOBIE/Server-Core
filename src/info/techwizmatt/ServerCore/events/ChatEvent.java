package info.techwizmatt.ServerCore.events;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.AsyncPlayerChatEvent;

import info.techwizmatt.ServerCore.Main;
import info.techwizmatt.ServerCore.Rank.Rank;
import net.md_5.bungee.api.ChatColor;

public class ChatEvent implements Listener{

	@EventHandler
	public void onChat(AsyncPlayerChatEvent event){
		Player user = event.getPlayer();
		
		if(Main.CustomChatDisplay){
			return;
		}
		if(!Main.Chat){
			event.setCancelled(true);
			user.sendMessage(ChatColor.RED + "Chat has been Disabled to Lower Server Lagg.");
			return;
		}
		int RankLevel = Rank.getRankLevel(user);
		String Message = event.getMessage();
		if(RankLevel >= Rank.ConvertRankNameToInt("mod")){
			Message = ChatColor.translateAlternateColorCodes('&', Message);
		}
		event.setFormat(user.getDisplayName() + " » " + Rank.getChatColor(RankLevel) + Message);
		event.setCancelled(true);
		

		
	}
	
}
