package info.techwizmatt.ServerCore.events;

import info.techwizmatt.ServerCore.API.Grade;
import info.techwizmatt.ServerCore.API.NPCSQL;
import info.techwizmatt.ServerCore.Main;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.SignChangeEvent;
import org.bukkit.block.Sign;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.logging.Level;

/**
 * Created by TJ on 1/25/2018.
 */
public class SignChange implements Listener {

    NPCSQL npcsql = new NPCSQL();
    @EventHandler
    public void onSignChnage(SignChangeEvent e){
        Player player = e.getPlayer();
        String first = Grade.getFirstPlace("elo",1);
        String seoncd = Grade.getSecondPlace("elo",2);
        String third = Grade.getThirdPlace("elo",3);

        Bukkit.getLogger().log(Level.INFO,"Started sign refreshing..");

        if(e.getLine(0).equalsIgnoreCase("FIRST")){
            Bukkit.getLogger().log(Level.INFO,"Gathered first");

            e.setLine(0,"§l- #1 -");
            e.setLine(1,first);
            e.setLine(2,"§oGrade: "+ Grade.getGrade(first,"USERNAME"));
            e.setLine(3,"§oWins: "+ Grade.getStat(first,"USERNAME","wins","rating"));


        }
        if(e.getLine(0).equalsIgnoreCase("SECOND")){
            Bukkit.getLogger().log(Level.INFO,"Gathered seoond");

            e.setLine(0,"§l- #2 -");
            e.setLine(1,seoncd);
            e.setLine(2,"§oGrade: "+ Grade.getGrade(seoncd,"USERNAME"));
            e.setLine(3,"§oWins: "+ Grade.getStat(seoncd,"USERNAME","wins","rating"));


                }
                if(e.getLine(0).equalsIgnoreCase("THIRD")){
                    Bukkit.getLogger().log(Level.INFO,"Gathered third");
                    e.setLine(0,"§l- #3 -");
                    e.setLine(1,third);
                    e.setLine(2,"§oGrade: "+ Grade.getGrade(third,"USERNAME"));
                    e.setLine(3,"§oWins: "+ Grade.getStat(third,"USERNAME","wins","rating"));


                }
                Bukkit.getLogger().log(Level.INFO,"Refresh complete ☺");
                new BukkitRunnable(){
                    @Override
                    public void run() {
                        Block b = player.getLocation().getBlock();
                        Sign sign = (Sign) b.getState();

                        if(b.getType() == Material.WALL_SIGN || b.getType() == Material.SIGN_POST){
                        }
                        if(sign.getLine(1).equalsIgnoreCase(first)){
                            Bukkit.getLogger().log(Level.INFO,"Gathered first");

                            sign.setLine(0,"§l- #1 -");
                            sign.setLine(1,first);
                            sign.setLine(2,"§oGrade: "+ Grade.getGrade(first,"USERNAME"));
                            sign.setLine(3,"§oWins: "+ Grade.getStat(first,"USERNAME","wins","rating"));


                        }
                        if(sign.getLine(1).equalsIgnoreCase(seoncd)){
                            Bukkit.getLogger().log(Level.INFO,"Gathered seoond");

                            sign.setLine(0,"§l- #2 -");
                            sign.setLine(1,seoncd);
                            sign.setLine(2,"§oGrade: "+ Grade.getGrade(seoncd,"USERNAME"));
                            sign.setLine(3,"§oWins: "+ Grade.getStat(seoncd,"USERNAME","wins","rating"));


                        }
                        if(sign.getLine(1).equalsIgnoreCase(third)){
                            Bukkit.getLogger().log(Level.INFO,"Gathered third");
                            sign.setLine(0,"§l- #3 -");
                            sign.setLine(1,third);
                            sign.setLine(2,"§oGrade: "+ Grade.getGrade(third,"USERNAME"));
                            sign.setLine(3,"§oWins: "+ Grade.getStat(third,"USERNAME","wins","rating"));


                        }
                    }
                }.runTaskTimer(Main.CorePluginCall,20,20*30);

    }
}
