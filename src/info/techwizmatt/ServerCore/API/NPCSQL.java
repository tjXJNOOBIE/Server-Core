package info.techwizmatt.ServerCore.API;

import info.techwizmatt.ServerCore.Main;
import info.techwizmatt.ServerCore.SqlDB.DatabaseCore;
import net.citizensnpcs.api.CitizensAPI;
import net.citizensnpcs.api.npc.NPC;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.block.Sign;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.scheduler.BukkitRunnable;
import org.omg.PortableInterceptor.ACTIVE;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.HashMap;
import java.util.logging.Level;

/**
 * Created by TJ on 1/25/2018.
 */
public class NPCSQL {

    public HashMap<NPC,String> npcs = new HashMap<>();


    public void setNPCS(World world) throws SQLException {

            DatabaseCore.SQLCONNECTIONOPEN();
            try {

                Statement statement = Main.sqlConnection.createStatement();
                ResultSet ServerSQLRAW = statement.executeQuery("SELECT * FROM `NPC`;");

                while(ServerSQLRAW.next()){
                    int x = ServerSQLRAW.getInt("X");
                    int y = ServerSQLRAW.getInt("Y");
                    int z = ServerSQLRAW.getInt("Z");
                    if(!Bukkit.getServerId().equalsIgnoreCase(ServerSQLRAW.getString("SERVERID"))){
                        Bukkit.getLogger().log(Level.INFO,"Server has no NPCs to set-up!");
                        Bukkit.getLogger().log(Level.INFO,"Server ID: " + Bukkit.getServerId());
                        return;
                    }
                    npcs.put((NPC) ServerSQLRAW.getArray("NPC"),"not yet set");
                    NPC npc = CitizensAPI.getNPCRegistry().createNPC(EntityType.PLAYER, "§e");
                        CitizensAPI.getNPCRegistry().getNPC((Entity) npc);
                    npc.setProtected(true);
                    npc.spawn(new Location(world,x,y,z));


                }

    } catch (SQLException e) {
                e.printStackTrace();
            }

    }

    public boolean isActive(NPC npc)throws SQLException{
        DatabaseCore.SQLCONNECTIONOPEN();
        boolean b = false;
        try {

            Statement statement = Main.sqlConnection.createStatement();
            ResultSet rs = statement.executeQuery("SELECT * FROM players WHERE NPC='" + npc + "'");
            if (rs.next() && (rs.getInt("ACTIVE") == 0)) {
                    b = false;
            }else{
                b = true;
            }


    } catch(SQLException e){
        e.printStackTrace();
    }
        return b;
    }

    public void createNPC(NPC npc,int active, Location location, int x,int y,int z ,World w,String type,String ServerID){
        DatabaseCore.SQLCONNECTIONOPEN();
        try {

            Statement statement = Main.sqlConnection.createStatement();
            statement.executeUpdate("INSERT INTO NPC (NPC,WORLD ,LOCATION, X, Y, Z, SERVERID, TYPE, ACTIVE) VALUES ('" +npc + "', '"+w+"', '"+location+"', "+x+", "+y+", "+z+", '"+ServerID+"','"+type+"', "+active+");");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public void createSign(String ID, Sign sign, int active, Location location, int x, int y, int z , World w,String type ,String ServerID){
        DatabaseCore.SQLCONNECTIONOPEN();
        try {

            Statement statement = Main.sqlConnection.createStatement();
            statement.executeUpdate("INSERT INTO SIGN (ID, SIGN,WORLD ,LOCATION, X, Y, Z, SERVERID, TYPE, ACTIVE) VALUES ('" +ID + "','" +sign + "', '"+w+"', '"+location+"', "+x+", "+y+", "+z+", '"+ServerID+"', '"+type+"',"+active+");");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void setActive(NPC npc,int active){
        DatabaseCore.SQLCONNECTIONOPEN();
        try {

            Statement statement = Main.sqlConnection.createStatement();
            statement.executeUpdate("UPDATE rating SET ACTIVE='" + active + "' WHERE NPC='" + npc + "'");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void setLocation(Location location, NPC npc){
        DatabaseCore.SQLCONNECTIONOPEN();
        try {

            Statement statement = Main.sqlConnection.createStatement();
            statement.executeUpdate("UPDATE rating SET LOCATION='" + location + "' WHERE NPC='" + npc + "'");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    public void setServerID(String serverID, NPC npc){
        DatabaseCore.SQLCONNECTIONOPEN();
        try {

            Statement statement = Main.sqlConnection.createStatement();
            statement.executeUpdate("UPDATE rating SET SERVERID='" + serverID + "' WHERE NPC='" + npc + "'");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    public void reloadNPCs(){
        Grade.getFirstPlace("elo",1);
        Grade.getSecondPlace("elo",2);
        Grade.getThirdPlace("elo",3);

        new BukkitRunnable(){
            int i;
            @Override
            public void run() {
                i++;
                if(i == 0){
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

                }
                if(i == 11){
                    i= -299;
                }
                Bukkit.getLogger().log(Level.INFO,"Reloaded LB NPCs");
            }
        }.runTaskTimer(Main.CorePluginCall,20,20*300);



    }
    }


