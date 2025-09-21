package info.techwizmatt.ServerCore.API;

import java.io.File;
import java.util.List;

import org.bukkit.Bukkit;
import org.bukkit.Chunk;
import org.bukkit.World;
import org.bukkit.WorldCreator;
import org.bukkit.entity.Player;

import info.techwizmatt.ServerCore.Main;
import net.md_5.bungee.api.ChatColor;

public class Worlds{

	public static void LoadNewWorlds(){
//		Bukkit.createWorld(WorldCreator.name(""));
		File Directory = Main.CorePluginCall.getServer().getWorldContainer();
		Bukkit.getLogger().info("Now getting files from Server Directory: C://" + Directory.getAbsolutePath() + "");
		for(File SelectedFile: Directory.listFiles()){
			if(SelectedFile.getName().equals("logs") || SelectedFile.getName().equals("plugins") || SelectedFile.getName().equals("crash-reports") || SelectedFile.getName().equals("ProtocolSupport-errlog") || SelectedFile.getName().toLowerCase().contains("debug") || SelectedFile.getName().toLowerCase().contains("the_end") || SelectedFile.getName().toLowerCase().contains("mstore")){
				
			}else{
				if(SelectedFile.getName().contains(".")){
					
				}else{
					
					if(SelectedFile.isFile()){
						
					}else{
					
					//Import this world.
					Bukkit.getLogger().info("NOW IMPORTING THE WORLD: " + SelectedFile.getName());
					try {
						Thread.sleep(1000);
					} catch (InterruptedException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
					World currentWorld = Bukkit.createWorld(WorldCreator.name(SelectedFile.getName()));
					currentWorld.setAutoSave(false);
					currentWorld.setStorm(false);
					currentWorld.setThundering(false);
					currentWorld.setWeatherDuration(0);
//					currentWorld.loadChunk(300,300);
					if(currentWorld.getWorldFolder().getName().toLowerCase().contains("lobby") || currentWorld.getWorldFolder().getName().toLowerCase().contains("hub")){
						Bukkit.getLogger().info(Bukkit.getServerName() + " has detected that " + currentWorld.getName() + " is a lobby server.");
						Main.LobbyWorlds.add(currentWorld);
					}
				}
				}
			}
		}
		
		
	}
	
	public static void LoadWorld(String worldName){
		Bukkit.getLogger().info("NOW CREATING THE WORLD : " + worldName + " ~ Warning that world could be creating...");
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		Bukkit.createWorld(WorldCreator.name(worldName));
	}
	
	public static void unLoadWorld(String worldName, Boolean SaveWorld){
		World selectedWorld = Bukkit.getWorld(worldName);
		if(selectedWorld == null)
		return;
		
		List<Player> PlayersInWorld = selectedWorld.getPlayers();
		for(Player user: PlayersInWorld){
			user.kickPlayer(ChatColor.RED + "You needed to be kicked because the world is being unloaded.");
		}
		Bukkit.unloadWorld(selectedWorld, SaveWorld);
		
	}
	
	
}
