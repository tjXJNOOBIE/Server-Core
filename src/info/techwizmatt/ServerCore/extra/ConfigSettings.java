package info.techwizmatt.ServerCore.extra;

import org.bukkit.Bukkit;

import info.techwizmatt.ServerCore.Main;

public class ConfigSettings {

	public static void AntiLag(Boolean setting){
		Main.antilag = setting;
		Main.CorePluginCall.getConfig().set("Setting.antilag", setting);
		Main.CorePluginCall.saveConfig();
		if(!setting){
			Main.AllowPlayerJoin = true;
			Main.BlockMovement = true;
			Main.PlayerVisable = true;
			Main.Chat = true;
	    }
	}
	
	public static void SpellCheck(Boolean setting){
		Main.spell = setting;
		Main.CorePluginCall.getConfig().set("Setting.spellcheck", setting);
		Main.CorePluginCall.saveConfig();
	}
	
}
