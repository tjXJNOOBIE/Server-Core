package info.techwizmatt.ServerCore.API;

import info.techwizmatt.ServerCore.SqlDB.DatabaseCore;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class SilentJoin {
	
	
	
	
	
	
	   public static Integer isSilentJoined(String uuid) {
		   DatabaseCore.SQLCONNECTIONOPEN();
    	   Integer i = Integer.valueOf(0);
    	      try {
				  Statement error = info.techwizmatt.ServerCore.Main.sqlConnection.createStatement();
				  ResultSet rs = error.executeQuery("SELECT * FROM players WHERE UUID='" + uuid + "'");
    	        if ((rs.next()) && (Integer.valueOf(rs.getInt("SILENTJOIN")) != null)) {}
    	        i = Integer.valueOf(rs.getInt("SILENTJOIN"));
    	      }
    	      catch (SQLException e) {
    	        e.printStackTrace();
    	      }
    	    
    	    return i;

    	  }

	   public static int setSilentJoin(int silentjoin, String uuid) throws SQLException {
		   Statement error = info.techwizmatt.ServerCore.Main.sqlConnection.createStatement();
		   error.executeUpdate("UPDATE players SET SILENTJOIN='" + silentjoin + "'" + "WHERE UUID='"+  uuid + "'");
	        return silentjoin;
	        }
	   
	   
	   public static boolean canSilentJoin(String uuid) {
		   if(isSilentJoined(uuid) == 1) {
			   return true;
		   }
		   if(isSilentJoined(uuid) == 0) {
			   return false;
		   }
		return false;
		   
	   }

}
