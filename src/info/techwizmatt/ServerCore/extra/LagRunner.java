package info.techwizmatt.ServerCore.extra;

import org.bukkit.Bukkit;
import org.bukkit.World;

import info.techwizmatt.ServerCore.Main;
import info.techwizmatt.ServerCore.API.Players;
import net.md_5.bungee.api.ChatColor;

public class LagRunner {

	public static void LagStatus(){
		Bukkit.getScheduler().scheduleSyncRepeatingTask(Main.CorePluginCall, new Runnable() {
			
			@Override
			public void run() {
				if(Main.antilag){
				Bukkit.dispatchCommand(new CommandSenderTPS(), "tps");
				Double TPS = Main.CurrentTPS;
				
				
				if(TPS >= 17){
					if(!Main.Chat){
						Main.Chat = true;
						Bukkit.broadcastMessage(Main.MainChatName + ChatColor.GREEN + "Chat has been Enable.");
					}
				}else{
					if(Main.Chat){
					Bukkit.broadcastMessage(Main.MainChatName + ChatColor.RED + "Chat has been Shutdown to decrease Lagg.");
					}
					Main.Chat = false;
				}
				
				if(TPS >= 15){
					if(!Main.PlayerVisable){
						Main.PlayerVisable = true;
						Bukkit.broadcastMessage(Main.MainChatName + ChatColor.GREEN + "Players are now visable.");
						for(World selectedWorld: Main.LobbyWorlds){
							Players.ShowPlayersInWorld(selectedWorld);
							
						}
					}
				}else{
					if(Main.PlayerVisable ){
						Bukkit.broadcastMessage(Main.MainChatName + ChatColor.RED + "Players have become invisable in the Lobby to decrease Lagg.");
					}
					Main.PlayerVisable = false;
					for(World selectedWorld: Main.LobbyWorlds){
						Players.HidePlayersInWorld(selectedWorld);
					}
				}
				
				if(TPS >= 14){
					if(!Main.BlockMovement){
						Main.BlockMovement = true;
						Bukkit.broadcastMessage(Main.MainChatName + ChatColor.GREEN + "Block Gravity has been enabled.");
					}
				}else{
					if(Main.BlockMovement){
						Bukkit.broadcastMessage(Main.MainChatName + ChatColor.RED + "Block Gravity has been disabled to decrease Lagg.");
					}
					Main.BlockMovement = false;
					
				}
				
				if(TPS >= 10){
					Main.AllowPlayerJoin = true;
				}else{
					if(Main.AllowPlayerJoin){
					Bukkit.broadcastMessage(ChatColor.RED + "" + ChatColor.BOLD + "The Server is Experiencing Immense Lagg, The Staff are trying to solve the issue.");
					Main.AllowPlayerJoin = false;
					}
				}
				}
			}
			
		}, 10000L, 10000L);
//		, 120000L, 120000L);
	}
	
}
