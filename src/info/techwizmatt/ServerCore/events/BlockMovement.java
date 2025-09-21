package info.techwizmatt.ServerCore.events;

import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockFromToEvent;
import org.bukkit.event.entity.EntityChangeBlockEvent;

import info.techwizmatt.ServerCore.Main;

public class BlockMovement implements Listener{
	
	@EventHandler
	public static void onBlockMoveMent(BlockFromToEvent event){
		if(!Main.BlockMovement){
			event.setCancelled(true);
		}
	}
	
	@EventHandler
	public static void onOtherBlockMovement(EntityChangeBlockEvent event){
		if(!Main.BlockMovement){
			event.setCancelled(true);
		}
	}
	
}
