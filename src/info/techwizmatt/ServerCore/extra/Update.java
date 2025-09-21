package info.techwizmatt.ServerCore.extra;

import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

import org.apache.commons.io.FileUtils;
import org.bukkit.Bukkit;

import info.techwizmatt.ServerCore.Main;

public class Update {

	public static boolean Available(){
		String CurrentVersion = Main.CorePluginCall.getDescription().getVersion();
		String OnlineVersion = "";
		

	    String sURL = "http://blimpsg.net/plugins/core/version.txt"; //just a string

	    // Connect to the URL using java's native library
	  
		URL url;
		try {
			url = new URL(sURL);
			HttpURLConnection connection = (HttpURLConnection) url.openConnection();
			connection.connect();
			
			String result = null;
		    StringBuffer sb = new StringBuffer();
		    InputStream is = null;

		    try {
		        is = new BufferedInputStream(connection.getInputStream());
		        BufferedReader br = new BufferedReader(new InputStreamReader(is));
		        String inputLine = "";
		        while ((inputLine = br.readLine()) != null) {
		            sb.append(inputLine);
		        }
		        result = sb.toString();
		    }
		    catch (Exception e) {
		        Bukkit.getLogger().info("Error reading InputStream");
		        result = null;
		    }
		    finally {
		        if (is != null) {
		            try { 
		                is.close(); 
		            } 
		            catch (IOException e) {
		            	 Bukkit.getLogger().info("Error closing InputStream");
		            }
		        }   
		    }

		    OnlineVersion = result;
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		Double CurrentV = Double.parseDouble(CurrentVersion);
		Double OnlineV = Double.parseDouble(OnlineVersion);
		Bukkit.getLogger().info("CORE UPDATE: Current: " + CurrentV + "-v Online: " +OnlineV + "-v");
		if(CurrentV <  OnlineV){
			Bukkit.getLogger().info("A UPDATE HAS BEEN FOUND FOR THE CORE!!!");
			return true;
		}
		
		
		
		return false;
	}
	
	public static void DownloadCore(){

		File Directory = Main.CorePluginCall.getServer().getWorldContainer();
		
		File Core = new File(Directory.getAbsolutePath().toString() + "/plugins/ServerCore.jar");
		
		Long OldFileSize = Core.length();
		
		Core.delete();
		try {
			
			FileUtils.copyURLToFile(new URL("http://blimpsg.net/plugins/core/ServerCore.jar"), Core);
			Core = new File(Directory.getAbsolutePath().toString() + "/plugins/ServerCore.jar");
			Bukkit.getLogger().info("Core Update has been Downloaded. From: " + OldFileSize + " Bytes | To: " + Core.length() + " Bytes");
			Thread.sleep(3000);
			
			if(PlugMan.CheckPlugman()){
				Bukkit.getLogger().info("Plugin Reload Starting");
				Bukkit.getServer().dispatchCommand(Bukkit.getServer().getConsoleSender(), "plugman reload core");
			}else{
//				Bukkit.getLogger().warning("Plugman was not found ... Aquiring now.");
////				PlugMan.DownloadPlugMan();
//				Bukkit.getLogger().info("Server Restart is required for new update and plugman to run... Restarting now...");
				Bukkit.getServer().dispatchCommand(Bukkit.getServer().getConsoleSender(), "restart");
			}
			
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public static void Update(){
		if(Update.Available()){
			DownloadCore();
		}
	}
	
	
}
