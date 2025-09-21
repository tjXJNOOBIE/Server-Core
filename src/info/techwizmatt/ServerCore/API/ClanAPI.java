package info.techwizmatt.ServerCore.API;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import info.techwizmatt.ServerCore.Main;
import info.techwizmatt.ServerCore.SqlDB.DatabaseCore;

public class ClanAPI {

	public static int getClanId(String PlayerUUID){
		DatabaseCore.SQLCONNECTIONOPEN();
		
		try {
			
			Statement statement = Main.sqlConnection.createStatement();
			ResultSet res = statement.executeQuery("SELECT * FROM `clans` WHERE `PLAYERUUID`='"+PlayerUUID+"';");
			if(res.next()){
				if(res.getInt("accepted") == 1){
					return res.getInt("CLANID");
				}
			}
			
				
		} catch (SQLException error) {
			Bukkit.getLogger().warning("MYSQL: SQLException Debug Command- " + error);
			String ConnectionRefusedError = "" + error;
				
				ConnectionRefusedError = ConnectionRefusedError.split(":")[0];
				
				
				Bukkit.getLogger().warning("Hey Matt - " + ConnectionRefusedError);
				
				if(ConnectionRefusedError == "com.mysql.jdbc.exceptions.jdbc4.Communications Exception"){

				}
		}
		
		return 0;
	}
	
	public static int UnAcceptedIntoClanGetClanID(String PlayerUUID){
		DatabaseCore.SQLCONNECTIONOPEN();
		
		try {
			
			Statement statement = Main.sqlConnection.createStatement();
			ResultSet res = statement.executeQuery("SELECT * FROM `clans` WHERE `PLAYERUUID`='"+PlayerUUID+"';");
			if(res.next())
				return res.getInt("CLANID");
			
				
		} catch (SQLException error) {
			Bukkit.getLogger().warning("MYSQL: SQLException Debug Command- " + error);
			String ConnectionRefusedError = "" + error;
				
				ConnectionRefusedError = ConnectionRefusedError.split(":")[0];
				
				
				Bukkit.getLogger().warning("Hey Matt - " + ConnectionRefusedError);
				
				if(ConnectionRefusedError == "com.mysql.jdbc.exceptions.jdbc4.Communications Exception"){

				}
		}
		
		return 0;
	}
	
	public static int getClanIdFromName(String ClanName){
		ClanName = ClanName.toLowerCase();
		DatabaseCore.SQLCONNECTIONOPEN();
		
		try {
			
			Statement statement = Main.sqlConnection.createStatement();
			ResultSet res = statement.executeQuery("SELECT * FROM `clans` WHERE `USERNAME`='"+ClanName+"';");
			if(res.next())			
			return res.getInt("CLANID");
			
			
		} catch (SQLException error) {
			Bukkit.getLogger().warning("MYSQL: SQLException Debug Command- " + error);
			String ConnectionRefusedError = "" + error;
				
				ConnectionRefusedError = ConnectionRefusedError.split(":")[0];
				
				
				Bukkit.getLogger().warning("Hey Matt - " + ConnectionRefusedError);
				
				if(ConnectionRefusedError == "com.mysql.jdbc.exceptions.jdbc4.Communications Exception"){

				}
		}
		return 0;
	}
	
	public static boolean isAcceptedClan(Player user, int ClanID){
		
		DatabaseCore.SQLCONNECTIONOPEN();
		
		try {
			
			Statement statement = Main.sqlConnection.createStatement();
			ResultSet res = statement.executeQuery("SELECT * FROM `clans` WHERE `PLAYERUUID`='"+user.getUniqueId().toString()+"';");
			if(res.next()){
			if(res.getInt("CLANID") == ClanID){
				if(res.getInt("accepted") == 1){
					return true;
				}
				return false;
			}
			}
			
		} catch (SQLException error) {
			Bukkit.getLogger().warning("MYSQL: SQLException Debug Command- " + error);
			String ConnectionRefusedError = "" + error;
				
				ConnectionRefusedError = ConnectionRefusedError.split(":")[0];
				
				
				Bukkit.getLogger().warning("Hey Matt - " + ConnectionRefusedError);
				
				if(ConnectionRefusedError == "com.mysql.jdbc.exceptions.jdbc4.Communications Exception"){

				}
		}
		
		return false;
	}
	
	public static void CreateClan(Player user, String ClanName, int Rank){
		DatabaseCore.SQLCONNECTIONOPEN();
		int ClanID = new Random().nextInt(999999999 - 10000000 + 1) + 10000000;
		try {
			
			Statement statement = Main.sqlConnection.createStatement();
			int res = statement.executeUpdate("INSERT INTO `clans`(`CLANID`, `NAME`, `PLAYERUUID`, `RANK`, `USERNAME`, `accepted`) VALUES ('"+ClanID+"','"+ClanName+"','"+user.getUniqueId().toString()+"','"+Rank+"','"+user.getName()+"','1');");
			
				
		} catch (SQLException error) {
			Bukkit.getLogger().warning("MYSQL: SQLException Debug Command- " + error);
			String ConnectionRefusedError = "" + error;
				
				ConnectionRefusedError = ConnectionRefusedError.split(":")[0];
				
				
				Bukkit.getLogger().warning("Hey Matt - " + ConnectionRefusedError);
				
				if(ConnectionRefusedError == "com.mysql.jdbc.exceptions.jdbc4.Communications Exception"){

				}
		}
		
	}
	
	public static void AcceptIntoClan(Player user){
		DatabaseCore.SQLCONNECTIONOPEN();
		
		try {
			
			Statement statement = Main.sqlConnection.createStatement();
			int res = statement.executeUpdate("UPDATE `clans` SET `accepted`='1', `removeTime`='0' WHERE `PLAYERUUID` = '"+user.getUniqueId().toString()+"';");
			
				
		} catch (SQLException error) {
			Bukkit.getLogger().warning("MYSQL: SQLException Debug Command- " + error);
			String ConnectionRefusedError = "" + error;
				
				ConnectionRefusedError = ConnectionRefusedError.split(":")[0];
				
				
				Bukkit.getLogger().warning("Hey Matt - " + ConnectionRefusedError);
				
				if(ConnectionRefusedError == "com.mysql.jdbc.exceptions.jdbc4.Communications Exception"){

				}
		}
		
	}
	
	public static void UpdatePlayerName(Player user){
		DatabaseCore.SQLCONNECTIONOPEN();
		
		try {
			
			Statement statement = Main.sqlConnection.createStatement();
			int res = statement.executeUpdate("UPDATE `clans` SET `USERNAME`='"+ user.getName() + "' WHERE `PLAYERUUID` = '"+user.getUniqueId().toString()+"';");
			
				
		} catch (SQLException error) {
			Bukkit.getLogger().warning("MYSQL: SQLException Debug Command- " + error);
			String ConnectionRefusedError = "" + error;
				
				ConnectionRefusedError = ConnectionRefusedError.split(":")[0];
				
				
				Bukkit.getLogger().warning("Hey Matt - " + ConnectionRefusedError);
				
				if(ConnectionRefusedError == "com.mysql.jdbc.exceptions.jdbc4.Communications Exception"){

				}
		}
		
	}
	
	public static void DeclineintoClan(String UserUUID){
		DatabaseCore.SQLCONNECTIONOPEN();
		
		try {
			
			Statement statement = Main.sqlConnection.createStatement();
			int res = statement.executeUpdate("DELETE FROM `clans` WHERE `PLAYERUUID` = '"+UserUUID+"';");
			
				
		} catch (SQLException error) {
			Bukkit.getLogger().warning("MYSQL: SQLException Debug Command- " + error);
			String ConnectionRefusedError = "" + error;
				
				ConnectionRefusedError = ConnectionRefusedError.split(":")[0];
				
				
				Bukkit.getLogger().warning("Hey Matt - " + ConnectionRefusedError);
				
				if(ConnectionRefusedError == "com.mysql.jdbc.exceptions.jdbc4.Communications Exception"){

				}
		}
		
	}
	
	public static void RemoveFromClan(String PlayerName){
		DatabaseCore.SQLCONNECTIONOPEN();
		
		try {
			
			Statement statement = Main.sqlConnection.createStatement();
			int res = statement.executeUpdate("DELETE FROM `clans` WHERE `USERNAME` = '"+PlayerName+"';");
			
				
		} catch (SQLException error) {
			Bukkit.getLogger().warning("MYSQL: SQLException Debug Command- " + error);
			String ConnectionRefusedError = "" + error;
				
				ConnectionRefusedError = ConnectionRefusedError.split(":")[0];
				
				
				Bukkit.getLogger().warning("Hey Matt - " + ConnectionRefusedError);
				
				if(ConnectionRefusedError == "com.mysql.jdbc.exceptions.jdbc4.Communications Exception"){

				}
		}
		
	}
	
	public static void KickFromClan(String Username){
		DatabaseCore.SQLCONNECTIONOPEN();
		Username = Username.toLowerCase();
		try {
			
			Statement statement = Main.sqlConnection.createStatement();
			int res = statement.executeUpdate("DELETE FROM `clans` WHERE `USERNAME` = '"+Username+"';");
			
				
		} catch (SQLException error) {
			Bukkit.getLogger().warning("MYSQL: SQLException Debug Command- " + error);
			String ConnectionRefusedError = "" + error;
				
				ConnectionRefusedError = ConnectionRefusedError.split(":")[0];
				
				
				Bukkit.getLogger().warning("Hey Matt - " + ConnectionRefusedError);
				
				if(ConnectionRefusedError == "com.mysql.jdbc.exceptions.jdbc4.Communications Exception"){

				}
		}
		
	}
	
	public static Long AcceptTime(String UserUUID){

		DatabaseCore.SQLCONNECTIONOPEN();
		
		try {
			
			Statement statement = Main.sqlConnection.createStatement();
			ResultSet res = statement.executeQuery("SELECT * FROM `clans` WHERE `PLAYERUUID`='"+UserUUID+"';");
			if(res.next())
			return res.getLong("removeTime");
	
		} catch (SQLException error) {
			Bukkit.getLogger().warning("MYSQL: SQLException Debug Command- " + error);
			String ConnectionRefusedError = "" + error;
				
				ConnectionRefusedError = ConnectionRefusedError.split(":")[0];
				
				
				Bukkit.getLogger().warning("Hey Matt - " + ConnectionRefusedError);
				
				if(ConnectionRefusedError == "com.mysql.jdbc.exceptions.jdbc4.Communications Exception"){

				}
		}
		
		return System.currentTimeMillis() / 1000L;

	}
	
	public static int TimeLeftToAccept(String UserUUID){
		long AcceptTime = ClanAPI.AcceptTime(UserUUID);
		long unixTime = System.currentTimeMillis() / 1000;
		long TimeLeft =  AcceptTime - unixTime;
		int MinLeft = ((int) TimeLeft / 60 ) ;
		if(AcceptTime == 0){
			return 0;
		}
		return MinLeft;
	}
	
	public static void InvitetoClan(Player user, String ClanName, int ClanID){
		DatabaseCore.SQLCONNECTIONOPEN();
		long unixTime = (System.currentTimeMillis() / 1000) + 3600;

		try {
			
			Statement statement = Main.sqlConnection.createStatement();
			int res = statement.executeUpdate("INSERT INTO `clans`(`CLANID`, `NAME`, `PLAYERUUID`, `RANK`, `USERNAME`, `accepted`, `removeTime`) VALUES ('"+ClanID+"','"+ClanName+"','"+user.getUniqueId().toString()+"','1','"+user.getName()+"','0','"+ unixTime +"')");
			
				
		} catch (SQLException error) {
			Bukkit.getLogger().warning("MYSQL: SQLException Debug Command- " + error);
			String ConnectionRefusedError = "" + error;
				
				ConnectionRefusedError = ConnectionRefusedError.split(":")[0];
				
				
				Bukkit.getLogger().warning("Hey Matt - " + ConnectionRefusedError);
				
				if(ConnectionRefusedError == "com.mysql.jdbc.exceptions.jdbc4.Communications Exception"){

				}
		}
		
	}
	
	public static String getClanName(int ClanID){
		DatabaseCore.SQLCONNECTIONOPEN();
		
		try {
			
			Statement statement = Main.sqlConnection.createStatement();
			ResultSet res = statement.executeQuery("SELECT * FROM `clans` WHERE `CLANID`='"+ClanID+"';");
			if(res.next())
			return res.getString("NAME");
				
		} catch (SQLException error) {
			Bukkit.getLogger().warning("MYSQL: SQLException Debug Command- " + error);
			String ConnectionRefusedError = "" + error;
				
				ConnectionRefusedError = ConnectionRefusedError.split(":")[0];
				
				
				Bukkit.getLogger().warning("Hey Matt - " + ConnectionRefusedError);
				
				if(ConnectionRefusedError == "com.mysql.jdbc.exceptions.jdbc4.Communications Exception"){

				}
		}
		
		return "N/A";
	}
	
	
	public static String ServerPortToServerName(int Port) {
		
		DatabaseCore.SQLCONNECTIONOPEN();
		
		try {
			
			Statement statement = Main.sqlConnection.createStatement();
			ResultSet ServerListSQLRAW = statement.executeQuery("SELECT * FROM `Servers` WHERE `ServerPort`='"+Port+"';");
			ServerListSQLRAW.next();
			 return ServerListSQLRAW.getString("ServerName");
			 

					  
				  
				
			
		} catch (SQLException error) {
			Bukkit.getLogger().warning("MYSQL: SQLException Debug Command- " + error);
			String ConnectionRefusedError = "" + error;
				
				ConnectionRefusedError = ConnectionRefusedError.split(":")[0];
				
				
				Bukkit.getLogger().warning("Hey Matt - " + ConnectionRefusedError);
				
				if(ConnectionRefusedError == "com.mysql.jdbc.exceptions.jdbc4.Communications Exception"){

				}
		}
		
		return "UNKNOWN SERVER";
			
		
	}
	
	
	public static List<String> getClanMembers(int ClanID){
		List<String> ClanMembers = new LinkedList<String>();
		DatabaseCore.SQLCONNECTIONOPEN();
		
		try {
			
			Statement statement = Main.sqlConnection.createStatement();
			ResultSet res = statement.executeQuery("SELECT * FROM `clans` WHERE `CLANID`='"+ClanID+"';");
			while(res.next()){
				ClanMembers.add(res.getString("USERNAME"));
			}

				
		} catch (SQLException error) {
			Bukkit.getLogger().warning("MYSQL: SQLException Debug Command- " + error);
			String ConnectionRefusedError = "" + error;
				
				ConnectionRefusedError = ConnectionRefusedError.split(":")[0];
				
				
				Bukkit.getLogger().warning("Hey Matt - " + ConnectionRefusedError);
				
				if(ConnectionRefusedError == "com.mysql.jdbc.exceptions.jdbc4.Communications Exception"){

				}
		}
		
		return ClanMembers;
	}
	
	public static List<String> getClanOfficersAndLeader(int ClanID){
		List<String> ClanMembers = new LinkedList<String>();
		DatabaseCore.SQLCONNECTIONOPEN();
		
		try {
			
			Statement statement = Main.sqlConnection.createStatement();
			ResultSet res = statement.executeQuery("SELECT * FROM `clans` WHERE `CLANID`='"+ClanID+"';");
			while(res.next()){
				if(res.getInt("RANK") >= 4){
					ClanMembers.add(res.getString("USERNAME"));
				}
			}

				
		} catch (SQLException error) {
			Bukkit.getLogger().warning("MYSQL: SQLException Debug Command- " + error);
			String ConnectionRefusedError = "" + error;
				
				ConnectionRefusedError = ConnectionRefusedError.split(":")[0];
				
				
				Bukkit.getLogger().warning("Hey Matt - " + ConnectionRefusedError);
				
				if(ConnectionRefusedError == "com.mysql.jdbc.exceptions.jdbc4.Communications Exception"){

				}
		}
		
		return ClanMembers;
	}
	
	public static int getClanRank(String PlayerUUID){
		DatabaseCore.SQLCONNECTIONOPEN();
		
		try {
			
			Statement statement = Main.sqlConnection.createStatement();
			ResultSet res = statement.executeQuery("SELECT * FROM `clans` WHERE `PLAYERUUID`='"+PlayerUUID+"';");
			if(res.next())
			return res.getInt("RANK");
				
		} catch (SQLException error) {
			Bukkit.getLogger().warning("MYSQL: SQLException Debug Command- " + error);
			String ConnectionRefusedError = "" + error;
				
				ConnectionRefusedError = ConnectionRefusedError.split(":")[0];
				
				
				Bukkit.getLogger().warning("Hey Matt - " + ConnectionRefusedError);
				
				if(ConnectionRefusedError == "com.mysql.jdbc.exceptions.jdbc4.Communications Exception"){

				}
		}
		
		return 0;
	}
	
	public static int getClanRankFromUsername(String Username){
		DatabaseCore.SQLCONNECTIONOPEN();
		Username = Username.toLowerCase();
		try {
			
			Statement statement = Main.sqlConnection.createStatement();
			ResultSet res = statement.executeQuery("SELECT * FROM `clans` WHERE `USERNAME`='"+Username+"';");
			if(res.next())
			return res.getInt("RANK");
				
		} catch (SQLException error) {
			Bukkit.getLogger().warning("MYSQL: SQLException Debug Command- " + error);
			String ConnectionRefusedError = "" + error;
				
				ConnectionRefusedError = ConnectionRefusedError.split(":")[0];
				
				
				Bukkit.getLogger().warning("Hey Matt - " + ConnectionRefusedError);
				
				if(ConnectionRefusedError == "com.mysql.jdbc.exceptions.jdbc4.Communications Exception"){

				}
		}
		
		return 0;
	}
	
	public static boolean ClanAccepted(String PlayerUUID){
		DatabaseCore.SQLCONNECTIONOPEN();
		
		try {
			
			Statement statement = Main.sqlConnection.createStatement();
			ResultSet res = statement.executeQuery("SELECT * FROM `clans` WHERE `PLAYERUUID`='"+PlayerUUID+"';");
			if(res.next()){
			if(res.getInt("accepted") == 1){
				return true;
			}
			}
			return false;
				
		} catch (SQLException error) {
			Bukkit.getLogger().warning("MYSQL: SQLException Debug Command- " + error);
			String ConnectionRefusedError = "" + error;
				
				ConnectionRefusedError = ConnectionRefusedError.split(":")[0];
				
				
				Bukkit.getLogger().warning("Hey Matt - " + ConnectionRefusedError);
				
				if(ConnectionRefusedError == "com.mysql.jdbc.exceptions.jdbc4.Communications Exception"){

				}
		}
		
		return false;
	}

	
	public static int ClanRankNameToNumber(String rank){
		if(rank.equalsIgnoreCase("member")){
			return 1;
		}
		if(rank.equalsIgnoreCase("noble")){
			return 2;
		}
		if(rank.equalsIgnoreCase("elite")){
			return 3;
		}
		if(rank.equalsIgnoreCase("officer")){
			return 4;
		}
		if(rank.equalsIgnoreCase("leader")){
			return 5;
		}
		return 0;
	}
	
	public static String ClanRankNumberToName(int rank){
		if(rank == 1){
			return "Member";
		}
		if(rank == 2){
			return "Noble";
		}
		if(rank == 3){
			return "Elite";
		}
		if(rank == 4){
			return "Officer";
		}
		if(rank == 5){
			return "Leader";
		}
		return "Member";
	}
	
	public static void SetRank(String PlayerName, int rank){
		DatabaseCore.SQLCONNECTIONOPEN();
		
		try {
			
			Statement statement = Main.sqlConnection.createStatement();
			int res = statement.executeUpdate("UPDATE `clans` SET `RANK`='"+ rank + "' WHERE `USERNAME` = '"+PlayerName+"';");
			
				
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
