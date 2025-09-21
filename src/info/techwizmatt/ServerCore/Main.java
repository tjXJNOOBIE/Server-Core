package info.techwizmatt.ServerCore;

import java.sql.Connection;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;

import info.techwizmatt.ServerCore.API.*;
import info.techwizmatt.ServerCore.Commands.*;
import info.techwizmatt.ServerCore.events.*;
import net.citizensnpcs.api.CitizensAPI;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.java.JavaPlugin;

import com.comphenix.protocol.PacketType;
import com.comphenix.protocol.ProtocolLibrary;
import com.comphenix.protocol.ProtocolManager;
import com.comphenix.protocol.events.ListenerPriority;
import com.comphenix.protocol.events.PacketAdapter;
import com.comphenix.protocol.events.PacketEvent;
import com.comphenix.protocol.events.PacketListener;
import com.google.common.io.ByteArrayDataInput;
import com.google.common.io.ByteArrayDataOutput;
import com.google.common.io.ByteStreams;

import Usage.Data;
import info.techwizmatt.ServerCore.AutoComplete.tabWTP;
import info.techwizmatt.ServerCore.SqlDB.DatabaseCore;
import info.techwizmatt.ServerCore.extra.Config;
import info.techwizmatt.ServerCore.extra.LagRunner;
import info.techwizmatt.ServerCore.extra.PacketHider;
import info.techwizmatt.ServerCore.extra.Ping;
import info.techwizmatt.ServerCore.extra.PlugMan;
import info.techwizmatt.ServerCore.extra.ServerProperties;
import info.techwizmatt.ServerCore.extra.Update;
import info.techwizmatt.ServerCore.extra.javasysmon.JavaSysMon;

public class Main extends JavaPlugin{
	
	public static Main CorePluginCall;
	public static HashMap<String, String> SQLdata = new HashMap<String, String>();
	public static LinkedList<World> LobbyWorlds = new LinkedList<World>();
	public static LinkedList<Player> InvisablePlayers = new LinkedList<Player>();
	public static Connection sqlConnection = null;
	
	public static Double CurrentTPS = 20.0; 

	FileConfiguration configFile = this.getConfig();
	
	public static String ShortName = "";
	public static String FullName = "";
	public static String Website = "";
	public static String MainIP = "";
	public static String UsServerIP = "";
	public static String EuServerIP = "";
	public static String MainChatName = "";	
	public static String ServerCountry = "";
	

	public static boolean antilag = true;
	public static boolean spell = true;
	public static boolean Chat = true;
	public static boolean PlayerVisable = true;
	public static boolean BlockMovement = true;
	public static boolean AllowPlayerJoin = true;
	public static boolean CustomChatDisplay = false;
	public static int ServerUsageId = 0;
	NPCSQL npcsql = new NPCSQL();

	public static List<Player> HiddenPacketPlayers = new LinkedList<Player>();
	
	public static ProtocolManager MainProtocolManager;

	@Override
	public void onLoad(){
		Main.MainProtocolManager = ProtocolLibrary.getProtocolManager();
	}
	
	@Override
	public void onEnable(){
		
		//THE MOST IMPORTANT VARIABLE \/
		CorePluginCall = this;  // WANNA DESTROY THE SERVER REMOVE THIS LINE OF CODE...
		//THE MOST IMPORTANT VARIABLE /\
		

	
		
		try {
			
		Config.ConfigStart(configFile);
		DatabaseCore.SQLSTARTCONNECTION();
		
		Config.AquireServerNames();
		
		ServerCountry = Country.DetectCountry();
		
		ServerUsageId = Data.RunUpdater();
		
		Bukkit.getPluginManager().registerEvents(new PlayerJoin(), CorePluginCall);
		Bukkit.getPluginManager().registerEvents(new ChatEvent(), CorePluginCall);
		Bukkit.getPluginManager().registerEvents(new PlayerTeleport(), CorePluginCall);
		Bukkit.getPluginManager().registerEvents(new BlockMovement(), CorePluginCall);
		Bukkit.getPluginManager().registerEvents(new SignChange(), CorePluginCall);

//		Main.CorePluginCall.getServer().getMessenger().registerIncomingPluginChannel(Main.CorePluginCall, "BungeeCord", new PluginMessaging()); 

		
		CorePluginCall.getCommand("wtp").setExecutor(new WTP());
		CorePluginCall.getCommand("wtp").setTabCompleter(new tabWTP());
		CorePluginCall.getCommand("reloadall").setExecutor(new RELOAD());
		CorePluginCall.getCommand("settings").setExecutor(new Settings());
		CorePluginCall.getCommand("ping").setExecutor(new PingCommand());
		CorePluginCall.getCommand("d").setExecutor(new DisguiseCMD());
		CorePluginCall.getCommand("disguise").setExecutor(new DisguiseCMD());
		CorePluginCall.getCommand("ud").setExecutor(new UnDisguiseCMD());
		CorePluginCall.getCommand("undisguise").setExecutor(new UnDisguiseCMD());
		CorePluginCall.getCommand("sj").setExecutor(new SilentJoinCMD());
		CorePluginCall.getCommand("silentjoin").setExecutor(new SilentJoinCMD());
		CorePluginCall.getCommand("reloadnpcs").setExecutor(new setNPC());
		CorePluginCall.getCommand("statnpc").setExecutor(new createNPC());

	    LagRunner.LagStatus();
	    ServerProperties.addNetworkCompression();
		//Worlds.LoadNewWorlds();
		Data.updateStats(new JavaSysMon());
		Ping.PingRunner();
		Disguise.setStandardDisguise();
		Disguise.readDisguise();
		Grade.registry = CitizensAPI.getNPCRegistry();
		npcsql.reloadNPCs();

		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		
		
	} 

	@Override
	public void onDisable(){
		Data.StopUpdater(ServerUsageId);
		Data.ServerStop();
	}
	
	

	
	
	
	
}
