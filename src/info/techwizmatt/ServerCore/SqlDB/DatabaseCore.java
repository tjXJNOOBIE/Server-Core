package info.techwizmatt.ServerCore.SqlDB;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import org.bukkit.Bukkit;

import info.techwizmatt.ServerCore.Main;
import info.techwizmatt.ServerCore.SqlDB.mysql.MySQL;

public class DatabaseCore {
	public static int RestartValue = 0;
	
	
	static public void SQLCONNECTIONOPEN(){
		Bukkit.getLogger().info("SQL OPEN CONNECTION HAS BEEN CALLED");
		try {
 			if(Main.sqlConnection.isClosed()){
 				 try {
 					 MySQL MySQL = new MySQL(Main.SQLdata.get("url"), Main.SQLdata.get("port") + "", Main.SQLdata.get("database") , Main.SQLdata.get("username") , Main.SQLdata.get("password"));
 					 Main.sqlConnection = MySQL.openConnection();
 					 Bukkit.getLogger().info("SQL CONNECTION IS OPEN FOR SQL QUERYS");
 					 
 				 		} catch (ClassNotFoundException error) {
 								Bukkit.getLogger().warning("MYSQL: ClassNotFoundExpetion - " + error);
 							} catch (SQLException error) {
 								Bukkit.getLogger().warning("MYSQL: SQLException - " + error);
 								String ConnectionRefusedError = "" + error;
 								
 								ConnectionRefusedError = ConnectionRefusedError.split(":")[0];
 								
 								
 								Bukkit.getLogger().warning("Hey Matt - " + ConnectionRefusedError);
 								
 								if(ConnectionRefusedError == "com.mysql.jdbc.exceptions.jdbc4.Communications Exception"){
 									SQLCONNECTIONOPEN();
 									Bukkit.getLogger().warning("CONNECTION REFUSED DETECTED. CALLING AGAIN...");
 								}
 							}
 						}
				} catch (SQLException error) {
 				Bukkit.getLogger().warning("MYSQL: SQLException - " + error);			
 		}
	}
	
	
	
	
	
	static public void SQLSTARTCONNECTION(){
		
		 try {
			 MySQL MySQL = new MySQL(Main.SQLdata.get("url"), Main.SQLdata.get("port") + "", Main.SQLdata.get("database") , Main.SQLdata.get("username") , Main.SQLdata.get("password"));
			 Main.sqlConnection = MySQL.openConnection();
			 Bukkit.getLogger().info("SQL CONNECTION STARTED");
		 		} catch (ClassNotFoundException error) {
						Bukkit.getLogger().warning("MYSQL: ClassNotFoundExpetion - " + error);
					} catch (SQLException error) {
						Bukkit.getLogger().warning("MYSQL: SQLException - " + error);
						
						Bukkit.getLogger().info("!------------------------------------!");
						Bukkit.getLogger().severe("ERROR STARTING SQL CONNECTION: Fix: Calling method again. restart tries: " + RestartValue);
						RestartValue = RestartValue + 1;
						Bukkit.getLogger().info("!------------------------------------!");
						Bukkit.getLogger().severe("SQL CONNECTION TRIES:" + RestartValue);
						Bukkit.getLogger().info("!------------------------------------!");
						if(RestartValue >= 6){
							Bukkit.getLogger().info("!------------------------------------!");
							Bukkit.getLogger().severe("Main WAS UNABLE TO CONNECT TO DATABASE. SHUTTING DOWN SERVER!");
							Bukkit.getLogger().severe("CHECK THE SQL SERVER OR CHECK Main.");
							Bukkit.getLogger().info("!------------------------------------!");
//							Bukkit.shutdown();
//							Bukkit.shutdown();
							Bukkit.getLogger().info("!------------------------------------!");
							Bukkit.getLogger().info("!------------------------------------!");
							Bukkit.getLogger().info("!------------------------------------!");
							Bukkit.getLogger().info("!------------------------------------!");
							Bukkit.getLogger().severe("If the server is not shutting down. force the shutdown now!");
							Bukkit.getLogger().severe("THE SERVER MAY BE FROZEN!");
							Bukkit.getLogger().info("!------------------------------------!");
							Bukkit.getLogger().info("!------------------------------------!");
							Bukkit.getLogger().info("!------------------------------------!");
							Bukkit.getLogger().info("!------------------------------------!");
							return;

							
						}
						try {
							Bukkit.getLogger().info("!------------------------------------!");
							Bukkit.getLogger().severe("PAUSING SERVER FOR 5 SECONDS BEFORE NEXT TRY!");
							Bukkit.getLogger().info("!------------------------------------!");
							Thread.sleep(5000);
							Bukkit.getLogger().info("...");Bukkit.getLogger().info("...");Bukkit.getLogger().info("...");
							Bukkit.getLogger().info("!------------------------------------!");
							Bukkit.getLogger().severe("TRYING SQLSTARTCONNECTION AGAIN.");
							Bukkit.getLogger().info("!------------------------------------!");
						} catch (InterruptedException e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
						}
						SQLSTARTCONNECTION();
					}

	}
	
	
	public static ResultSet executeQuery(String SQLQUERY){
		DatabaseCore.SQLCONNECTIONOPEN();
		

			try {
				Statement statement = Main.sqlConnection.createStatement();
				ResultSet results = statement.executeQuery(SQLQUERY);
				return results;

			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			return null;
			
		
		}
	
	public static int executeUpdate(String SQLQUERY){
		DatabaseCore.SQLCONNECTIONOPEN();
		

			try {
				Statement statement = Main.sqlConnection.createStatement();
				return statement.executeUpdate(SQLQUERY);
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			return 0;
			
		
		}
	
	
	
}


