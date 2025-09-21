package info.techwizmatt.ServerCore.AutoComplete;

import java.util.ArrayList;
import java.util.List;

import org.bukkit.Bukkit;
import org.bukkit.World;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;

public class tabWTP implements TabCompleter{

	@Override
	public List<String> onTabComplete(CommandSender sender, Command cmd, String label, String[] args) {
		if(cmd.getName().equalsIgnoreCase("wtp")){
			if(args.length >= 1){
				List<World> Worlds = Bukkit.getWorlds();
				ArrayList<String> worldNames = new ArrayList<String>();
				for(World selected: Worlds){
					worldNames.add(selected.getName());
				}
				return worldNames;
			}
			return null;
		}
		return null;
	}

}
