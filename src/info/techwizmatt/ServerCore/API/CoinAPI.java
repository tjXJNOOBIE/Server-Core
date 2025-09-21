package info.techwizmatt.ServerCore.API;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;

import org.apache.commons.codec.binary.Base64;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import info.techwizmatt.ServerCore.Main;
import info.techwizmatt.ServerCore.SqlDB.DatabaseCore;



public class CoinAPI {

	public static int GetTokens(Player user){
		
		DatabaseCore.SQLCONNECTIONOPEN();
		
		try {

			Statement statement = Main.sqlConnection.createStatement();
			ResultSet ServerSQLRAW = statement.executeQuery("SELECT * FROM `players_data` WHERE `UUID`= '"+user.getUniqueId().toString()+"';");
			if(ServerSQLRAW.next()){
				return ServerSQLRAW.getInt("tokens");
			}
			
			
		} catch (SQLException error) {
			Bukkit.getLogger().warning("MYSQL: SQLException Debug Command- " + error);
			String ConnectionRefusedError = "" + error;
				
				ConnectionRefusedError = ConnectionRefusedError.split(":")[0];
				
				
				Bukkit.getLogger().warning("Hey DEVS - " + ConnectionRefusedError);
				
				if(ConnectionRefusedError == "com.mysql.jdbc.exceptions.jdbc4.Communications Exception"){
					Bukkit.getLogger().warning("CONNECTION REFUSED DETECTED!");
				}
		}
		return 0;
		
		
		
	}
	
	public static int GetTokensFromUsername(String user){
		
		DatabaseCore.SQLCONNECTIONOPEN();
		
		try {

			Statement statement = Main.sqlConnection.createStatement();
			ResultSet ServerSQLRAW = statement.executeQuery("SELECT * FROM `players_data` WHERE `last_username`= '"+user+"';");
			if(ServerSQLRAW.next()){
				return ServerSQLRAW.getInt("tokens");
			}
			
			
		} catch (SQLException error) {
			Bukkit.getLogger().warning("MYSQL: SQLException Debug Command- " + error);
			String ConnectionRefusedError = "" + error;
				
				ConnectionRefusedError = ConnectionRefusedError.split(":")[0];
				
				
				Bukkit.getLogger().warning("Hey DEVS - " + ConnectionRefusedError);
				
				if(ConnectionRefusedError == "com.mysql.jdbc.exceptions.jdbc4.Communications Exception"){
					Bukkit.getLogger().warning("CONNECTION REFUSED DETECTED!");
				}
		}
		return 0;
		
		
		
	}
	

	public static int ApplyBooster(String UUID, int AddingAmount){
		
		ResultSet results = DatabaseCore.executeQuery("SELECT * FROM `Boosters` WHERE `UUID` = '"+UUID+"'");
		try {
			if(results.next()){
				Double boosterPercentage = results.getDouble("percentage");
				Double boosterMultiplyer = boosterPercentage / 100.0;
				Long endTime = results.getLong("end_time");
				
				Long timeStamp = new Date().getTime() / 1000;
				
				if(timeStamp >= endTime){
					RemoveBooster(UUID);
					return AddingAmount;
				}else{
					
					int FullAmount = (int) (AddingAmount + (AddingAmount * boosterMultiplyer));
			
					return FullAmount;
				}

			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return 0;
	}
	
	public static boolean ActivateBooster(String UUID,int Percentage, int HoursLasting){
		
		int AddingSeconds = HoursLasting * 3600;
		
		Long timeStamp = new Date().getTime() / 1000;
		 
		Long endingTime = timeStamp + AddingSeconds;
		
		ResultSet results = DatabaseCore.executeQuery("SELECT * FROM `Boosters` WHERE `UUID` = '"+UUID+"'");
		try {
			if(results.next()){
				Double boosterPercentage = results.getDouble("percentage");
				Double boosterMultiplyer = boosterPercentage / 100.0;
				Long endTime = results.getLong("end_time");
				
				
				if(timeStamp >= endTime){
					RemoveBooster(UUID);
				}else{
					 return false;
				}

			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		//Check to see if the User has the booster.
		List<HashMap<String, Integer>> currentBoosters = getBoosters(UUID);
		
		if(currentBoosters == null){
			return false;
		}
		
		boolean FoundBooster = false;
		
		LinkedList<HashMap<String, Integer>> playerBoosters = new LinkedList<HashMap<String, Integer>>();
		
		for(HashMap<String, Integer> selectedBooster: currentBoosters ){
			
			int percentageData = (int) selectedBooster.get("percentage");
			int Hours = (int) selectedBooster.get("hours");
			
			if(percentageData == Percentage && Hours == HoursLasting && FoundBooster == false){
				FoundBooster = true;
			}else{
				
				HashMap<String, Integer> newBoosters = new HashMap<String,Integer>();
				
				newBoosters.put("percentage", percentageData);
				newBoosters.put("hours", Hours);
				
				playerBoosters.add(newBoosters);
			}
		}
		if(FoundBooster){
			SetBoosters(playerBoosters, UUID);
			DatabaseCore.executeUpdate("INSERT INTO `Boosters`(`UUID`, `percentage`, `end_time`) VALUES ('"+UUID+"',"+Percentage+","+endingTime+")");
		}
		
		return FoundBooster;
		
	}
	
	public static boolean AddBooster(String UUID, int Percentage, int HoursLasting){
		
		List<HashMap<String, Integer>> currentBoosters = getBoosters(UUID);
		
		if(currentBoosters == null){
			currentBoosters = new LinkedList<HashMap<String, Integer>>();
		}
		HashMap<String, Integer> boosters = new HashMap<String, Integer>();

		boosters.put("percentage", Percentage);
		boosters.put("hours", HoursLasting);
		
		currentBoosters.add(boosters);
		
		if(SetBoosters(currentBoosters, UUID)){
			return true;
		}
		return false;
	}
	
	public static List<HashMap<String, Integer>> getBoosters(String UUID){
		
		LinkedList<HashMap<String, Integer>> playerBoosters = new LinkedList<HashMap<String, Integer>>();
		
		
		ResultSet results = DatabaseCore.executeQuery("SELECT * FROM `players_data` WHERE `UUID` = '"+UUID+"'");
		
		try {
			if(results.next()){
				String rawHashBooster = results.getString("Boosters");
				byte[] decodedBytes = Base64.decodeBase64(rawHashBooster);
				String[] decode1 = new String(decodedBytes).split(",");
				for(String boosterSet: decode1){
					HashMap<String, Integer> boosters = new HashMap<String, Integer>();

					String[] boosterData = boosterSet.split(";");

					if(boosterData[0] != null){
						boosters.put("percentage", Integer.parseInt(boosterData[0]));
						boosters.put("hours", Integer.parseInt(boosterData[1]));
					
						playerBoosters.add(boosters);
					}
					
				}
				
				return playerBoosters;

			}
		} catch (Exception e) {
			// TODO: handle exception
		}
		
		
		return null;
	}
	
	public static boolean SetBoosters(List<HashMap<String, Integer>> Boosters, String UUID){
		
		String boosterString = "";
		
		for(HashMap<String, Integer> boosterData: Boosters){
			int Multiplyer =  boosterData.get("percentage");
			int Hours =  boosterData.get("hours");
			String set = Multiplyer + ";" + Hours + ",";
			
			boosterString = set + boosterString;
			
		}
		
		String encodedBytes = Base64.encodeBase64String(boosterString.getBytes());

		if(DatabaseCore.executeUpdate("UPDATE `players_data` SET `Boosters`='"+ new String(encodedBytes)+"' WHERE `UUID` = '"+UUID+"'") >= 1){
			return true;
		}
		
		return false;
	}
	
	public static void RemoveBooster(String UUID){
		DatabaseCore.executeUpdate("DELETE FROM `Boosters` WHERE `UUID` = '"+UUID+"'");
	}
	
	public static void AddTokens(Player user, int AddingAmount){
		int CurrentTokens = GetTokens(user);
		int NewTokenAmount = CurrentTokens + ApplyBooster(user.getUniqueId().toString(), AddingAmount);
		setTokens(user, NewTokenAmount);
	}
	
	public static void AddTokensByUsername(String user, int AddingAmount){
		int CurrentTokens = GetTokensFromUsername(user);
		int NewTokenAmount = CurrentTokens + ApplyBooster(Players.GetPlayerUUID(user), AddingAmount);
		setTokensByUsername(user, NewTokenAmount);
	}
	
	
	public static void subtractTokens(Player user, int SubtractingAmount){
		int CurrentTokens = GetTokens(user);
		int NewTokenAmount = CurrentTokens - SubtractingAmount;
		setTokens(user, NewTokenAmount);

	}
	
	public static void subtractTokensByUsername(String user, int SubtractingAmount){
		int CurrentTokens = GetTokensFromUsername(user);
		int NewTokenAmount = CurrentTokens - SubtractingAmount;
		setTokensByUsername(user, NewTokenAmount);

	}
	
	public static void setTokensByUsername(String user, int NewTokenAmount){
		DatabaseCore.SQLCONNECTIONOPEN();
		
		try {
			
			Statement statement = Main.sqlConnection.createStatement();
			int res = statement.executeUpdate("UPDATE `players_data` SET `tokens`='"+NewTokenAmount+"' WHERE `last_username` = '"+user+"';");
			
				
		} catch (SQLException error) {
			Bukkit.getLogger().warning("MYSQL: SQLException Debug Command- " + error);
			String ConnectionRefusedError = "" + error;
				
				ConnectionRefusedError = ConnectionRefusedError.split(":")[0];
				
				
				Bukkit.getLogger().warning("Hey Matt - " + ConnectionRefusedError);
				
				if(ConnectionRefusedError == "com.mysql.jdbc.exceptions.jdbc4.Communications Exception"){

				}
		}
	}
	
	public static void setTokens(Player user, int NewTokenAmount){
		DatabaseCore.SQLCONNECTIONOPEN();
		
		try {
			
			Statement statement = Main.sqlConnection.createStatement();
			int res = statement.executeUpdate("UPDATE `players_data` SET `tokens`='"+NewTokenAmount+"' WHERE `UUID` = '"+user.getUniqueId().toString()+"';");
			
				
		} catch (SQLException error) {
			Bukkit.getLogger().warning("MYSQL: SQLException Debug Command- " + error);
			String ConnectionRefusedError = "" + error;
				
				ConnectionRefusedError = ConnectionRefusedError.split(":")[0];
				
				
				Bukkit.getLogger().warning("Hey Matt - " + ConnectionRefusedError);
				
				if(ConnectionRefusedError == "com.mysql.jdbc.exceptions.jdbc4.Communications Exception"){

				}
		}
	}
}
