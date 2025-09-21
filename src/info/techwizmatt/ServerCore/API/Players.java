package info.techwizmatt.ServerCore.API;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import info.techwizmatt.ServerCore.SqlDB.DatabaseCore;


public class Players {


	public static boolean PlayerExists(String PlayerName){
		ResultSet results = DatabaseCore.executeQuery("SELECT * FROM `players_data` WHERE `last_username` = '"+PlayerName+"'");
		
		try {
			if(results.next()){
				return true;
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return false;
	}
	
public static String GetPlayerUUID(String PlayerName){
	ResultSet results = DatabaseCore.executeQuery("SELECT * FROM `players_data` WHERE `last_username` = '"+PlayerName+"'");
	
	try {
		if(results.next()){
			return results.getString("UUID"); 
		}
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	
	return "";
	}

	public static void HidePlayersInWorld(World SelectedWorld){
		List<Player> Players = SelectedWorld.getPlayers();
		for(Player currentUser: Players){
			for(Player user: Players){
				currentUser.hidePlayer(user);
			}
		}
		
	}
	public static void ShowPlayersInWorld(World SelectedWorld){
		List<Player> Players = SelectedWorld.getPlayers();
		for(Player currentUser: Players){
			for(Player user: Players){
				currentUser.showPlayer(user);
			}
		}
		
	}
	
	public static void SubtractCrateKey(String UUID){
		
		DatabaseCore.executeUpdate("UPDATE `players_data` SET `crateKeys`=" + (GetNumberOfCrateKeys(UUID) - 1) +" WHERE `UUID` = '"+UUID+"'");
		
	}
	
	public static int GetNumberOfCrateKeys(String UUID){
		ResultSet results = DatabaseCore.executeQuery("SELECT * FROM `players_data` WHERE `UUID` = '"+UUID+"'");
		
		try {
			if(results.next()){
				return results.getInt("crateKeys"); 
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return 0;
		}

	
	

	
}
