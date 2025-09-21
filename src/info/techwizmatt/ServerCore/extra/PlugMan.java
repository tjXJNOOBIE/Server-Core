package info.techwizmatt.ServerCore.extra;

import java.io.File;
import java.net.URL;


import org.apache.commons.io.FileUtils;
import org.bukkit.Bukkit;
import org.bukkit.plugin.PluginDescriptionFile;

import info.techwizmatt.ServerCore.Main;

public class PlugMan {

	public static void DownloadPlugMan(){

		File Directory = Main.CorePluginCall.getServer().getWorldContainer();
		File PlugMan = new File(Directory.getAbsolutePath().toString() + "/plugins/PlugMan.jar");
		try {
			
			FileUtils.copyURLToFile(new URL("http://blimpsg.net/plugins/PlugMan.jar"), PlugMan);
			Bukkit.getLogger().info("PlugMan has been Downloaded.");
			Thread.sleep(3000);
			Bukkit.getServer().dispatchCommand(Bukkit.getServer().getConsoleSender(), "restart");
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public static Boolean CheckPlugman(){
		File Directory = Main.CorePluginCall.getServer().getWorldContainer();
		File Plugins = new File(Directory.getAbsolutePath().toString() + "/plugins");
		for(File SelectedFile: Plugins.listFiles()){
			if(SelectedFile.getName().toLowerCase().contains(".jar")){
				if(SelectedFile.getName().toLowerCase().contains("PlugMan.jar")){
					
					try {
						PluginDescriptionFile PlugManDescription = Main.CorePluginCall.getPluginLoader().getPluginDescription(SelectedFile);
						Bukkit.getLogger().info(PlugManDescription.getFullName() + " : " + PlugManDescription.getVersion());
						return true;
					} catch (Exception e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}

				}else{
					Bukkit.getLogger().warning("Server Does not Contain PlugMan!!! \n The Server will now try to download and restart.");
				}
			}
		}
		DownloadPlugMan();
		return false;
	}
	
	public static void RemovePlugMan(){
		File Directory = Main.CorePluginCall.getServer().getWorldContainer();
		File Plugins = new File(Directory.getAbsolutePath().toString() + "/plugins");
		for(File SelectedFile: Plugins.listFiles()){
			if(SelectedFile.getName().toLowerCase().contains(".jar")){
				if(SelectedFile.getName().toLowerCase().contains("plugman")){
					if(SelectedFile.delete()){
						Bukkit.getLogger().info("PlugMan Deleted");
					}
				}
			}
		}
	}
	
}
