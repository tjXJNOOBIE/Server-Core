package info.techwizmatt.ServerCore.Commands;

import java.io.File;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.PluginDescriptionFile;

import info.techwizmatt.ServerCore.Main;

public class RELOAD implements CommandExecutor{

	@Override
	public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
		File Directory = Main.CorePluginCall.getServer().getWorldContainer();
		File Plugins = new File(Directory.getAbsolutePath().toString() + "/plugins");
		if(sender.isOp()){
			for(File CurrentFile: Plugins.listFiles()){
				if(CurrentFile.getName().toLowerCase().contains(".jar") || CurrentFile.getName().toLowerCase().contains("protocolsupport") || CurrentFile.getName().toLowerCase().contains("protocollib")){
					try {
						PluginDescriptionFile PluginMainName = Main.CorePluginCall.getPluginLoader().getPluginDescription(CurrentFile);
						Bukkit.getLogger().info("Loading: " + CurrentFile.getName() + " | MAIN: " + PluginMainName);

						Class<?> classMain = Class.forName(PluginMainName.getMain());

						Main.CorePluginCall.getPluginLoader().disablePlugin((Plugin) CurrentFile);
						Main.CorePluginCall.getPluginLoader().loadPlugin(CurrentFile);
				
					} catch (Exception e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
				}
			}
		}
		return false;
	}

}
