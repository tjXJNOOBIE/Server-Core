package info.techwizmatt.ServerCore.Rank;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;

import org.bukkit.entity.Player;

import info.techwizmatt.ServerCore.SqlDB.DatabaseCore;
import net.md_5.bungee.api.ChatColor;

public class Rank {

	public static HashMap<Player, Integer> QuedRankLevel = new HashMap<Player, Integer>();
	

	public static int getRankLevel(Player user){
		
		ResultSet results = DatabaseCore.executeQuery("SELECT * FROM `players_data` WHERE `UUID` = '"+ user.getUniqueId().toString() +"'");

		try {
			if(results.next()){
				return results.getInt("RankLevel");
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return 0;
		
	}

	public static int getRankLevelFromUsername(String username){

		ResultSet results = DatabaseCore.executeQuery("SELECT * FROM `players_data` WHERE `LAST_USERNAME` = '"+ username +"'");

		try {
			if(results.next()){
				return results.getInt("RankLevel");
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return 0;

	}
	
	public static String getChatColor(int RankLevel){
		ResultSet results = DatabaseCore.executeQuery("SELECT * FROM `ranks` WHERE `rankLevel` = "+ RankLevel);
		try {
			if(results.next()){
				return ChatColor.translateAlternateColorCodes('&', results.getString("chatColor"));
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return null;
	}
	
	public static String getDisplayColor(int RankLevel){
		ResultSet results = DatabaseCore.executeQuery("SELECT * FROM `ranks` WHERE `rankLevel` = "+ RankLevel);
		try {
			if(results.next()){
				return ChatColor.translateAlternateColorCodes('&', results.getString("rankDisplay"));
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return null;
	}
	
	
	
	public static int SetPlayerRank(String PlayerUUID, int RankLevel){
		int set = DatabaseCore.executeUpdate("UPDATE `players_data` SET `RankLevel`= '"+RankLevel+"' WHERE `UUID` = '"+PlayerUUID+"'");
		return set;
	}
	
	public static int ConvertRankNameToInt(String RankName){
		ResultSet results = DatabaseCore.executeQuery("SELECT * FROM `ranks` WHERE `rankName` = '"+RankName+"'");
		try {
			if(results.next()){
				return results.getInt("rankLevel");
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return 0;
	}
	
}
