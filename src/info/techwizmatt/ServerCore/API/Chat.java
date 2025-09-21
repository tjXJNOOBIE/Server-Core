package info.techwizmatt.ServerCore.API;

import info.techwizmatt.ServerCore.Main;
import net.md_5.bungee.api.ChatColor;

public class Chat {
	
	public static String MainChatName(){
		return ChatColor.translateAlternateColorCodes('&', Main.MainChatName);	
	}
	
}
