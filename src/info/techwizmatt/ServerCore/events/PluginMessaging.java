package info.techwizmatt.ServerCore.events;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.plugin.messaging.PluginMessageListener;

import com.google.common.io.ByteArrayDataInput;
import com.google.common.io.ByteStreams;



public class PluginMessaging implements PluginMessageListener {



@Override
public void onPluginMessageReceived(String channel, Player user, byte[] args) {
	
	ByteArrayDataInput in = ByteStreams.newDataInput(args);
	String subchannel = in.readUTF();

    
    
}

}