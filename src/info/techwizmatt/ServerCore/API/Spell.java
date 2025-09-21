package info.techwizmatt.ServerCore.API;

import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

import org.bukkit.Bukkit;

import info.techwizmatt.ServerCore.Main;

public class Spell {

	public static String Check(String word){
		
		if(Main.spell){
	    String sURL = "http://techwizmatt.info/extra/spell/word.php?q=" + word; //just a string

	    // Connect to the URL using java's native library
	  
		URL url;
		try {
			url = new URL(sURL);
			HttpURLConnection connection = (HttpURLConnection) url.openConnection();
			connection.connect();
			
			String result = null;
		    StringBuffer sb = new StringBuffer();
		    InputStream is = null;

		    try {
		        is = new BufferedInputStream(connection.getInputStream());
		        BufferedReader br = new BufferedReader(new InputStreamReader(is));
		        String inputLine = "";
		        while ((inputLine = br.readLine()) != null) {
		            sb.append(inputLine);
		        }
		        result = sb.toString();
		    }
		    catch (Exception e) {
		        Bukkit.getLogger().info("Error reading InputStream");
		        result = null;
		    }
		    finally {
		        if (is != null) {
		            try { 
		                is.close(); 
		            } 
		            catch (IOException e) {
		            	 Bukkit.getLogger().info("Error closing InputStream");
		            }
		        }   
		    }

		    return result;
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return null;
		}else{
			return word;
		}
		
	}
	
}
