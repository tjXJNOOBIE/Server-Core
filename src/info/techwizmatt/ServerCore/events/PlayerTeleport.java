package info.techwizmatt.ServerCore.events;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.event.server.ServerCommandEvent;

import info.techwizmatt.ServerCore.Main;

public class PlayerTeleport implements Listener{

	@EventHandler
	public void onPlayerTeleport(PlayerTeleportEvent event){
		Player user = event.getPlayer();
		if(Main.LobbyWorlds.contains(event.getFrom().getWorld())){
			if(!Main.LobbyWorlds.contains(event.getTo().getWorld())){
				for(Player selectedUser: Bukkit.getOnlinePlayers()){
					user.showPlayer(selectedUser);
				}
			}
		}
	}
	


	
}
