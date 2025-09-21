package info.techwizmatt.ServerCore.extra;

import java.io.File;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.bukkit.Bukkit;
import org.bukkit.configuration.file.FileConfiguration;

import info.techwizmatt.ServerCore.Main;
import info.techwizmatt.ServerCore.SqlDB.Database;
import info.techwizmatt.ServerCore.SqlDB.DatabaseCore;
import net.md_5.bungee.api.ChatColor;

public class Config {

	public static void ConfigStart(FileConfiguration configFile){
		
		configFile.addDefault("CONFIGFILESET", true);
		configFile.addDefault("SQL.url", "0.0.0.0");
		configFile.addDefault("SQL.port", 3306);
		configFile.addDefault("SQL.database", "default");
		configFile.addDefault("SQL.username", "root");
		configFile.addDefault("SQL.password", "PassWord!123");
		configFile.addDefault("ServerIP.us", "us.server.com");
		configFile.addDefault("ServerIP.eu", "eu.server.com");
		configFile.addDefault("Chat.DefaultChatName", "&c&lServerName");
		configFile.addDefault("Setting.antilag", true);
		configFile.addDefault("Setting.spellcheck", true);
		configFile.options().copyDefaults(true);
		
		if(!configFile.getBoolean("CONFIGFILE")){
			Main.CorePluginCall.saveConfig();
		}
		
		Bukkit.getLogger().info("CONFIG.YML DATA:");
		Bukkit.getLogger().info("-----------------------------");
		Bukkit.getLogger().info("SQL.url : " + configFile.getString("SQL.url"));
		Bukkit.getLogger().info("SQL.port : " + configFile.getInt("SQL.port"));
		Bukkit.getLogger().info("SQL.database : " + configFile.getString("SQL.database"));
		Bukkit.getLogger().info("SQL.username : " + configFile.getString("SQL.username"));
		Bukkit.getLogger().info("SQL.password : " + configFile.getString("SQL.password"));
		Bukkit.getLogger().info("ServerIP.us : " + configFile.getString("ServerIP.us"));
		Bukkit.getLogger().info("ServerIP.eu : " + configFile.getString("ServerIP.eu"));
		Bukkit.getLogger().info("Chat.DefaultChatName : " + configFile.getString("Chat.DefaultChatName"));
		Bukkit.getLogger().info("Setting.antilag : " + configFile.getBoolean("Setting.antilag"));
		Bukkit.getLogger().info("Setting.spellcheck : " + configFile.getBoolean("Setting.spellcheck"));
		Bukkit.getLogger().info("-----------------------------");
		Bukkit.getLogger().info("The Server is now Paused for 5 Seconds for you to review information.");
		
		Main.CorePluginCall.saveDefaultConfig();
		try {
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			
			e.printStackTrace();
			Bukkit.shutdown();
		}
		Main.SQLdata.clear();
		Main.SQLdata.put("url", configFile.getString("SQL.url"));
		Main.SQLdata.put("port", configFile.getInt("SQL.port") + "");
		Main.SQLdata.put("database", configFile.getString("SQL.database"));
		Main.SQLdata.put("username", configFile.getString("SQL.username"));
		Main.SQLdata.put("password", configFile.getString("SQL.password"));
		Main.UsServerIP = configFile.getString("ServerIP.us");
		Main.EuServerIP = configFile.getString("ServerIP.eu");
		Main.MainChatName = configFile.getString("Chat.DefaultChatName");
		Main.antilag = configFile.getBoolean("Setting.antilag");
		Main.spell = configFile.getBoolean("Setting.spellcheck");
		Bukkit.getLogger().info("All Information has been applied to the Core.");
	}	

	public static void AquireServerNames(){
		ResultSet Data = DatabaseCore.executeQuery("SELECT * FROM `ServerInfo` WHERE `Active` = 1");
		
		try {
			if(Data.next()){
			Main.FullName = Data.getString("FullName");
			Main.ShortName = Data.getString("ShortName");
			Main.Website = Data.getString("website");
			Main.MainIP = Data.getString("ip");
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
}
