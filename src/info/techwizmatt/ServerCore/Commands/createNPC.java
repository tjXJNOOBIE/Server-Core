package info.techwizmatt.ServerCore.Commands;

import info.techwizmatt.ServerCore.API.NPCSQL;
import info.techwizmatt.ServerCore.Main;
import info.techwizmatt.ServerCore.Rank.Rank;
import javafx.print.PageLayout;
import net.citizensnpcs.api.CitizensAPI;
import net.citizensnpcs.api.npc.NPC;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.event.player.PlayerTeleportEvent;

/**
 * Created by TJ on 2/3/2018.
 */
public class createNPC implements CommandExecutor {


    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        Player player = (Player) sender;
        World world = player.getWorld();
        int x = (int) player.getLocation().getX();
        int y = (int) player.getLocation().getY();
        int z = (int) player.getLocation().getZ();

        NPCSQL npcsql = new NPCSQL();
        if (Rank.getRankLevel(player) >= 10) {
            if (args.length==0) {
                sender.sendMessage(Main.FullName + "§cUsage: /statnpc <first/second/third>");
                return false;
            }else {


                if (args[0].equalsIgnoreCase("first")) {
                    NPC npc = CitizensAPI.getNPCRegistry().createNPC(EntityType.PLAYER, "§e");
                    npc.setProtected(true);
                    npc.spawn(new Location(world, x, y, z));
                    npcsql.createNPC(npc, 1, player.getLocation(), x, y, z, world,"§e", Bukkit.getServerId());
                }

                if (args[0].equalsIgnoreCase("second")) {
                    NPC npc = CitizensAPI.getNPCRegistry().createNPC(EntityType.PLAYER, "§c");
                    npc.setProtected(true);

                    npc.spawn(new Location(world, x, y, z));
                    npcsql.createNPC(npc, 1, player.getLocation(), x, y, z, world,"§c", Bukkit.getServerId());
                }
                if (args[0].equalsIgnoreCase("third")) {
                    NPC npc = CitizensAPI.getNPCRegistry().createNPC(EntityType.PLAYER, "§6");
                    npc.setProtected(true);
                    npc.spawn(new Location(world, x, y, z));
                    npcsql.createNPC(npc, 1, player.getLocation(), x, y, z, world, "§6",Bukkit.getServerId());
                }
            }

        } else {
            sender.sendMessage(Main.ShortName + "§cYou don't have permission to use this command!");
        }

        return false;

    }
}



