package info.techwizmatt.ServerCore.API;

import org.bukkit.Bukkit;

import info.techwizmatt.ServerCore.Main;

public class Country {

	public static String DetectCountry(/* will return "us" for United States - will return "eu" for Europe */){
		int ServerPort = Bukkit.getServer().getPort();
		if(Status.ServerOnline(Main.UsServerIP, ServerPort)){
			
			return "us";
		}else if(Status.ServerOnline(Main.EuServerIP, ServerPort)){
			

			return "eu";
		}else{
			return "us";
		}
	}
	
}
