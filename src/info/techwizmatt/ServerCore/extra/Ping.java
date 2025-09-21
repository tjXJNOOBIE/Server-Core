package info.techwizmatt.ServerCore.extra;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.regex.Pattern;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import info.techwizmatt.ServerCore.Main;
import net.md_5.bungee.api.ChatColor;

public class Ping {


	
	public static int getPing(Player p) {
		Class<?> CPClass;
		

		String serverName  = Bukkit.getServer().getClass().getPackage().getName();
		String serverVersion = serverName.substring(serverName.lastIndexOf(".") + 1, serverName.length());
		
		try {
			CPClass = Class.forName("org.bukkit.craftbukkit." + serverVersion + ".entity.CraftPlayer");
			Object CraftPlayer = CPClass.cast(p);

			Method getHandle = CraftPlayer.getClass().getMethod("getHandle", new Class[0]);
			Object EntityPlayer = getHandle.invoke(CraftPlayer, new Object[0]);

			Field ping = EntityPlayer.getClass().getDeclaredField("ping");

			return ping.getInt(EntityPlayer) / 2;
		} catch (Exception e) {
				e.printStackTrace();
		}
		return 0;
	}
	
    
    public static void PingRunner(){
    	Bukkit.getScheduler().scheduleSyncRepeatingTask(Main.CorePluginCall, new Runnable() {
			
			@Override
			public void run() {
								
				for(Player selectedUser: Bukkit.getOnlinePlayers()){
					
					int CurrentPing = getPing(selectedUser);
					

					
					if(CurrentPing >= 300){
						
						if(Main.HiddenPacketPlayers.contains(selectedUser)){
							selectedUser.sendMessage(ChatColor.RED + "ATTENTION: " + ChatColor.GOLD + "Your Ping is " + ChatColor.DARK_RED + CurrentPing + ChatColor.GOLD + ". Certain Objects will still be hidden to improve latency.");

						}else{
							selectedUser.sendMessage(ChatColor.RED + "ATTENTION: " + ChatColor.GOLD + "Your Ping is " + ChatColor.DARK_RED + CurrentPing + ChatColor.GOLD + ". Certain Objects will be hidden to improve latency.");
							Main.HiddenPacketPlayers.add(selectedUser);
						}
						
					}else{
						if(Main.HiddenPacketPlayers.contains(selectedUser)){
							Main.HiddenPacketPlayers.remove(selectedUser);
							selectedUser.sendMessage(ChatColor.RED + "ATTENTION: " + ChatColor.GOLD + "Your Ping is " + ChatColor.GREEN + CurrentPing + ChatColor.GOLD + ". Latency has been improved and the Objects will return to normal.");

						}
					}
				}
				
			}
		}, 200, 6000L);
    }
	
}
