package info.techwizmatt.ServerCore.extra;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;


import org.bukkit.Bukkit;

import com.google.common.io.Files;

import info.techwizmatt.ServerCore.Main;

public class ServerProperties {
	
	public static File getPropertiesFile(){
		String RootDir = Main.CorePluginCall.getServer().getWorldContainer().getAbsolutePath();
		File ServerPropertiesFile = new File(RootDir + "/server.properties");
		
		return ServerPropertiesFile;
		
	}
	
	public static void addNetworkCompression() throws Exception{
		File PropertiesFile = getPropertiesFile();
		if(PropertiesFile != null){
			if(HasNetworkCompressionOn(PropertiesFile)){
				Bukkit.getLogger().info("Network Compression is On.");
			}else{
				//TimeToAddNetworkCompression
				BufferedWriter Props = new BufferedWriter(new FileWriter(PropertiesFile, true));
				Props.append("network-compression-threshold=512");
				Props.close();
				
				Bukkit.getLogger().info("NETWORK COMPRESSION HAS BEEN ADDED.");
				Bukkit.getLogger().warning("A restart is required for effect to take. Now Restarting...");
				Thread.sleep(5000);
				Bukkit.dispatchCommand(Bukkit.getServer().getConsoleSender(), "restart");
				Bukkit.shutdown();
				Bukkit.shutdown();
				
			}
		}else{
			Bukkit.getLogger().info("Network Compression Error: NULL PROPERTIES FILE.");
		}
	}
	
	public static boolean HasNetworkCompressionOn(File PropertiesFile) throws Exception{
		
		for(String line :Files.readLines(PropertiesFile, StandardCharsets.UTF_8)){
			if(line.contains("network-compression-threshold")){
				if(line.contains("-1")){
					return false;
				}
				return true;
			}
		}
		
		return false;
	}
	public static String showPropFile() throws IOException{
		String PropText = null;
		
		for(String line :Files.readLines(getPropertiesFile(), StandardCharsets.UTF_8)){
			Bukkit.getLogger().info(line);
			PropText = PropText + line + "\n";
		}
		return PropText;
		
	}
	
}
