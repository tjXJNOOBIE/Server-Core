package info.techwizmatt.ServerCore.events;

import info.techwizmatt.ServerCore.API.Disguise;
import info.techwizmatt.ServerCore.API.SilentJoin;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerQuitEvent;

/**
 * Created by TJ on 12/31/2017.
 */
public class PlayerQuit implements Listener {

    @EventHandler
    public void onQuit(PlayerQuitEvent e) {
        Player player = e.getPlayer();
        String uuiduser = e.getPlayer().getUniqueId().toString();
        if(SilentJoin.isSilentJoined(uuiduser)==1){
            e.setQuitMessage(null);
        }

    }
}
