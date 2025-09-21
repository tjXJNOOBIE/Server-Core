package info.techwizmatt.ServerCore.API;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketAddress;
import java.net.SocketTimeoutException;

import info.techwizmatt.ServerCore.Main;


public class Status {

	public static boolean ServerOnline(String ServerIP, int ServerPort){
		if(ServerIP == null){
			ServerIP = Main.MainIP;
		}
	SocketAddress sockaddr = new InetSocketAddress(ServerIP, ServerPort);
	// Create your socket
	Socket socket = new Socket();
	boolean online = true;
	// Connect with 10 s timeout
	try {
	    socket.connect(sockaddr, 500);
	} catch (SocketTimeoutException stex) {
	    // treating timeout errors separately from other io exceptions
	    // may make sense
	    online=false;
	} catch (IOException iOException) {
	    online = false;    
	} finally {
	    // As the close() operation can also throw an IOException
	    // it must caught here
	    try {
	        socket.close();
	    } catch (IOException ex) {
	        // feel free to do something moderately useful here, eg log the event
	    }

	}
	// Now, in your initial version all kinds of exceptions were swallowed by
	// that "catch (Exception e)".  You also need to handle the IOException
	// exec() could throw:
	if(!online){
		return false; // FALSE!!!
	}else{      
		
	}
	return true;
	}
	
	
}
