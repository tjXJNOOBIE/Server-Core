package info.techwizmatt.ServerCore.API;

import info.techwizmatt.ServerCore.Rank.Rank;
import info.techwizmatt.ServerCore.SqlDB.DatabaseCore;
import net.citizensnpcs.api.CitizensAPI;
import net.citizensnpcs.api.npc.NPC;
import net.citizensnpcs.api.npc.NPCDataStore;
import net.citizensnpcs.api.npc.NPCRegistry;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Iterator;

/**
 * Created by TJ on 7/1/2017.
 */
public class Grade {
    public static NPCRegistry registry;
    NPCSQL npcsql = new NPCSQL();
    public static boolean playerDoesntExists(String uuid) {
        DatabaseCore.SQLCONNECTIONOPEN();
        try {
            Statement error = info.techwizmatt.ServerCore.Main.sqlConnection.createStatement();
            ResultSet rs = error.executeQuery("SELECT * FROM `rating` WHERE `PLAYERUUID`=\'" + uuid + "\';");
            if (rs.next()) {
                return rs.getString("UUID") == null;
            }
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
    public static boolean playerExists(String uuidorUsername, String column) {
        DatabaseCore.SQLCONNECTIONOPEN();
        try {
            Statement error = info.techwizmatt.ServerCore.Main.sqlConnection.createStatement();
            ResultSet rs = error.executeQuery("SELECT * FROM rating WHERE "+column+"='" + uuidorUsername + "'");
            if (rs.next()) {
                return rs.getString(uuidorUsername) != null;
            }
            return true;
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public static int getGradePoints(String usernameORuuid, String colunm) {
        Integer i = Integer.valueOf(0);
        try {
            Statement error = info.techwizmatt.ServerCore.Main.sqlConnection.createStatement();
            ResultSet rs = error.executeQuery("SELECT * FROM rating WHERE "+colunm+"='" + usernameORuuid + "'");
            if ((rs.next()) && (Integer.valueOf(rs.getInt("ELO")) != null)) {
            }
            i = (rs.getInt("ELO"));
            while (rs.next()) {
                i = rs.getInt("ELO");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }


        return i;
    }

    public static void userExists() {

    }

    public static int getPlacementMatches(String usernameORuuid, String colunm) {
        Integer i = Integer.valueOf(0);
        try {
            Statement error = info.techwizmatt.ServerCore.Main.sqlConnection.createStatement();
            ResultSet rs = error.executeQuery("SELECT * FROM rating WHERE "+colunm+"='" + usernameORuuid + "'");
            if ((rs.next()) && (Integer.valueOf(rs.getInt("PLACEMENTS")) != null)) {
            }
            i = (rs.getInt("PLACEMENTS"));
            while (rs.next()) {
                i = rs.getInt("PLACEMENTS");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }


        return i;
    }

    public static int getTillNextRank(String usernameORuuid, String colunm) {
        Integer i = Integer.valueOf(0);
        try {
            Statement error = info.techwizmatt.ServerCore.Main.sqlConnection.createStatement();
            ResultSet rs = error.executeQuery("SELECT * FROM rating WHERE "+colunm+"='" + usernameORuuid + "'");
            if ((rs.next()) && (Integer.valueOf(rs.getInt("TILLNEXTRANK")) != null)) {
            }
            i = (rs.getInt("TILLNEXTRANK"));
            while (rs.next()) {
                i = rs.getInt("TILLNEXTRANK");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }


        return i;
    }
    public static int getStat(String usernameORuuid, String colunm, String statfor, String table) {
        Integer i = Integer.valueOf(0);
        try {
            Statement error = info.techwizmatt.ServerCore.Main.sqlConnection.createStatement();
            ResultSet rs = error.executeQuery("SELECT * FROM " +table +" WHERE "+colunm+"='" + usernameORuuid + "'");
            if ((rs.next()) && (Integer.valueOf(rs.getInt(statfor)) != null)) {
            }
            i = (rs.getInt(statfor));
            while (rs.next()) {
                i = rs.getInt(statfor);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }


        return i;
    }

    public static void createPlayer(String username, String uuid) {
        Player p = Bukkit.getPlayer(username);
        String playeruuid = p.getUniqueId().toString();

        if (playerDoesntExists(playeruuid)) {
            try {
                Statement error = info.techwizmatt.ServerCore.Main.sqlConnection.createStatement();
                error.executeUpdate("INSERT INTO rating (UUID, USERNAME, RATING) VALUES ('" + uuid + "','" + username + "', "+1.00+");");

            } catch (SQLException e) {
                e.printStackTrace();
            }

        } else {
            if (playerExists(playeruuid,"UUID")) {
                return;
            }
        }
    }

    public static void setGrade(String uuid, String grade) {
        try {
            Statement error = info.techwizmatt.ServerCore.Main.sqlConnection.createStatement();
            error.executeUpdate("UPDATE rating SET GRADE='" + grade + "' WHERE UUID='" + uuid + "'");

        } catch (SQLException e) {
            e.printStackTrace();
        }


    }
    public static void setRating(String uuid, int grade) {
        try {
            Statement error = info.techwizmatt.ServerCore.Main.sqlConnection.createStatement();
            error.executeUpdate("UPDATE rating SET RATING='" + grade + "' WHERE UUID='" + uuid + "'");

        } catch (SQLException e) {
            e.printStackTrace();
        }


    }
    public static void setPlacements(String uuid, int placement) {
        try {
            Statement error = info.techwizmatt.ServerCore.Main.sqlConnection.createStatement();
            error.executeUpdate("UPDATE rating SET PLACEMENTS='" + placement + "' WHERE UUID='" + uuid + "'");
        } catch (SQLException e) {
            e.printStackTrace();
        }

    }
    public static void setPoints(String uuid, int points) {
        Statement error = null;
        try {
            error = info.techwizmatt.ServerCore.Main.sqlConnection.createStatement();
            error.executeUpdate("UPDATE rating SET PLACEMENTS='" + points + "' WHERE UUID='" + uuid + "'");

        } catch (SQLException e) {
            e.printStackTrace();
        }


    }
    public static void setTillNextRank(String uuid, int tillnext) {
        try {
           Statement error = info.techwizmatt.ServerCore.Main.sqlConnection.createStatement();
            error.executeUpdate("UPDATE rating SET TILLNEXTRANK='" + tillnext + "' WHERE UUID='" + uuid + "'");

        } catch (SQLException e) {
            e.printStackTrace();
        }


    }



    public static String getGrade(String usernameORuuid, String colunm){

        String grade = "";
        if(getGradePoints(usernameORuuid,colunm) >= 100){
            grade = "§4§oF-";
        }
        if(getGradePoints(usernameORuuid,colunm) >= 200){
            grade = "§4§oF";
        }
        if(getGradePoints(usernameORuuid,colunm) >= 300){
            grade = "§4§oF+";
        }
        if(getGradePoints(usernameORuuid,colunm) >= 400){
            grade = "§c§oD-";
        }
        if(getGradePoints(usernameORuuid,colunm) >= 500){
            grade = "§c§oD";
        }
        if(getGradePoints(usernameORuuid,colunm) >= 600){
            grade = "§c§oD+";
        }
        if(getGradePoints(usernameORuuid,colunm) >= 700){
            grade = "§e§oC-";
        }
        if(getGradePoints(usernameORuuid,colunm) >= 800){
            grade = "§e§oC";
        }
        if(getGradePoints(usernameORuuid,colunm) >= 900){
            grade = "§e§oC+";
        }
        if(getGradePoints(usernameORuuid,colunm) >= 1000){
            grade = "§6§oB-";
        }
        if(getGradePoints(usernameORuuid,colunm) >= 1100){
            grade = "§6§oB";
        }
        if(getGradePoints(usernameORuuid,colunm) >= 1200){
            grade = "§6§oB+";
        }
        if(getGradePoints(usernameORuuid,colunm) >= 1300){
            grade = "§a§oA-";
        }
        if(getGradePoints(usernameORuuid,colunm) >= 1400){
            grade = "§a§oA";
        }
        if(getGradePoints(usernameORuuid,colunm) >= 1500){
            grade = "§a§oA+";
        }
        if(getGradePoints(usernameORuuid,colunm) >= 1600){
            grade = "§a§o§lE";
        }
        return grade;
    }

    public static String getTillNextBar(String usernameORuuid, String colunm){

        String till = "";

        if(getTillNextRank(usernameORuuid,colunm) >= 100){
            return till = "§8[§4::::::::::::::::::::§8]";
        }
        if(getTillNextRank(usernameORuuid,colunm) >= 95){
            return till = "§8[§a:::§4:::::::::::::::::§8]";
        }
        if(getTillNextRank(usernameORuuid,colunm) >= 90){
            return till = "§8[§a::::§4::::::::::::::::§8]";
        }
        if(getTillNextRank(usernameORuuid,colunm) >= 85){
            return till = "§8[§a:::::§4:::::::::::::::§8]";
        }
        if(getTillNextRank(usernameORuuid,colunm) >= 80){
            return till = "§8[§a::::::§4::::::::::::::§8]";
        }
        if(getTillNextRank(usernameORuuid,colunm) >= 75){
            return  till = "§8[§a:::::::§4:::::::::::::§8]";
        }
        if(getTillNextRank(usernameORuuid,colunm) >= 60){
            return  till = "§8[§a::::::::§4::::::::::::§8]";
        }
        if(getTillNextRank(usernameORuuid,colunm) >= 55){
            return  till = "§8[§a:::::::::§4:::::::::::§8]";
        }
        if(getTillNextRank(usernameORuuid,colunm) >= 50){
            return  till = "§8[§a::::::::::§4::::::::::§8]";
        }
        if(getTillNextRank(usernameORuuid,colunm) >= 45){
            return   till = "§8[§a:::::::::::§4:::::::::§8]";
        }
        if(getTillNextRank(usernameORuuid,colunm) >= 40){
            return  till = "§8[§a::::::::::::§4::::::::§8]";
        }
        if(getTillNextRank(usernameORuuid,colunm) >= 35){
            return   till = "§8[§a:::::::::::::§4:::::::§8]";
        }
        if(getTillNextRank(usernameORuuid,colunm) >= 30){
            return  till = "§8[§a::::::::::::::§4::::::§8]";
        }
        if(getTillNextRank(usernameORuuid,colunm) >= 25){
            return  till = "§8[§a:::::::::::::::§4:::::§8]";
        }
        if(getTillNextRank(usernameORuuid,colunm) >= 20){
            return till = "§8[§a::::::::::::::::§4::::§8]";
        }
        if(getTillNextRank(usernameORuuid,colunm) >= 15){
            return  till = "§8[§a:::::::::::::::::§4:::§8]";
        }
        if(getTillNextRank(usernameORuuid,colunm) >= 10){
            return  till = "§8[§a::::::::::::::::::§4::§8]";
        }
        if(getTillNextRank(usernameORuuid,colunm) >= 5){
            return  till = "§8[§a:::::::::::::::::::§4:§8]";
        }
        if(getTillNextRank(usernameORuuid,colunm) == 1){
            return till = "§8[§a::::::::::::::::::::§8]";
        }

        return "§4Error Getting Bar";
    }
    public static String getFirstPlace(String statfor, int place) {
        String name = "§cPlayer";

        try {


            Statement error = info.techwizmatt.ServerCore.Main.sqlConnection.createStatement();
            ResultSet rs = error.executeQuery("select * from rating order by "+statfor+ " desc limit " + place);

            if (rs.next()) {
                name = rs.getString("USERNAME");
            } else {
                name = "§cError";
            }


        } catch (SQLException e) {
            e.printStackTrace();
        }
        Iterator localIterator;
        for (Iterator<NPC> rs = registry.iterator(); rs.hasNext(); localIterator.hasNext()) {
            NPC npcs = (NPC) rs.next();
            localIterator = Bukkit.getOnlinePlayers().iterator();

            Player player = (Player) localIterator.next();
            if ((npcs.getName().contains(ChatColor.YELLOW + ""))) {
                npcs.setName(name+ChatColor.YELLOW);

            }

        }
        return name;
    }
    public static String getSecondPlace(String statfor, int place) {
        String name = "§cPlayer";

        try {


            Statement error = info.techwizmatt.ServerCore.Main.sqlConnection.createStatement();
            ResultSet rs = error.executeQuery("select * from rating order by "+statfor+ " desc limit " + place);

            if (rs.next()&&rs.next()) {
                name = rs.getString("USERNAME");
            } else {
                name = "§cError";
            }


        } catch (SQLException e) {
            e.printStackTrace();
        }
        Iterator localIterator;
        for (Iterator<NPC> rs = registry.iterator(); rs.hasNext(); localIterator.hasNext()) {
            NPC npcs = (NPC) rs.next();
            localIterator = Bukkit.getOnlinePlayers().iterator();

            Player player = (Player) localIterator.next();
            if ((npcs.getName().contains(ChatColor.RED + ""))) {
                npcs.setName( name +ChatColor.RED);
            }

        }
        return name;
    }
    public static String getThirdPlace(String statfor, int place) {
        String name = "§cPlayer";

        try {


            Statement error = info.techwizmatt.ServerCore.Main.sqlConnection.createStatement();
            ResultSet rs = error.executeQuery("select * from rating order by "+statfor+ " desc limit " + place);

            if (rs.next()&&rs.next()&&rs.next()) {
                name = rs.getString("USERNAME");
            } else {
                name = "§cError";
            }


        } catch (SQLException e) {
            e.printStackTrace();
        }
        Iterator localIterator;
        for (Iterator<NPC> rs = registry.iterator(); rs.hasNext(); localIterator.hasNext()) {
            NPC npcs = (NPC) rs.next();
            localIterator = Bukkit.getOnlinePlayers().iterator();

            Player player = (Player) localIterator.next();
            if ((npcs.getName().contains(ChatColor.GOLD+""))) {
                npcs.setName(name+ChatColor.GOLD);
            }

        }
        return name;
    }
    public void runQuit(Player p){

    }
}