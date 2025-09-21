package info.techwizmatt.ServerCore.Commands;

import info.techwizmatt.ServerCore.API.Grade;
import info.techwizmatt.ServerCore.Main;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.logging.Level;

/**
 * Created by TJ on 1/25/2018.
 */
public class setNPC implements CommandExecutor {
        public int time = 0;
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        Player player = (Player)sender;
        if(sender instanceof Player) {
            new BukkitRunnable(){
                int i = time;
                @Override
                public void run() {
                    i++;
                    if(i == 3){
                        Grade.getFirstPlace("elo",1);
                        Bukkit.getLogger().log(Level.INFO,"Reloaded 1st place");

                    }
                    if(i == 5){
                        Grade.getSecondPlace("elo",2);
                        Bukkit.getLogger().log(Level.INFO,"Reloaded 2nd place");

                    }
                    if(i == 10){
                        Grade.getThirdPlace("elo",3);
                        Bukkit.getLogger().log(Level.INFO,"Reloaded 3rd place");
                        cancel();
                    }

                    Bukkit.getLogger().log(Level.INFO,"Reloading LB NPCs.. " + i);
                }
            }.runTaskTimer(Main.CorePluginCall,20,20);


        }else{
            Grade.getFirstPlace("elo",1);
            Grade.getSecondPlace("elo",2);
            Grade.getThirdPlace("elo",3);
        }
        sender.sendMessage("Reloaded LB NPCs");
        return false;
    }




    }
