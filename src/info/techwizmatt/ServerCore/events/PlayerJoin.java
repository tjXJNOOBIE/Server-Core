package info.techwizmatt.ServerCore.events;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import info.techwizmatt.ServerCore.API.Disguise;
import info.techwizmatt.ServerCore.API.SilentJoin;
import org.bukkit.World;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerMoveEvent;

import info.techwizmatt.ServerCore.Main;
import info.techwizmatt.ServerCore.Rank.Rank;
import net.md_5.bungee.api.ChatColor;
import org.bukkit.scheduler.BukkitRunnable;

public class PlayerJoin implements Listener{
	

	
	
	@EventHandler
	public void onPlayerJoin(PlayerJoinEvent event) throws SQLException {
		Player user = event.getPlayer();
		String uuiduser = user.getUniqueId().toString();
		String name = user.getName();
		event.setJoinMessage("");
		int RankLevel = Rank.getRankLevel(user);
		Rank.QuedRankLevel.put(user, RankLevel);
		Disguise.createPlayer(name,uuiduser);
		if(SilentJoin.isSilentJoined(uuiduser)==1){
			event.setJoinMessage(null);
		}
		new BukkitRunnable(){
			@Override
			public void run() {
				if(Disguise.isDisguised(user)){
					try {
						Disguise.setDisguiseName(user,uuiduser);
					} catch (SQLException e) {
						e.printStackTrace();
					}
				}
			}
		}.runTaskLater(Main.CorePluginCall,20*5);

		if(RankLevel >= Rank.ConvertRankNameToInt("Developer")){
			user.setOp(true);
			user.setWhitelisted(true);
		}else{
			user.setOp(false);
		}
		
		String DisplayName = Rank.getDisplayColor(RankLevel) + user.getName() + ChatColor.RESET;
		
		if(!Main.AllowPlayerJoin){
			user.kickPlayer(ChatColor.RED + "Sorry, The Server is Experiencing Amense Lag, New Players cannot join till the server is Stable.");
		}
		
		if(!Main.PlayerVisable){
			for(World CurrentWorld : Main.LobbyWorlds){
				List<Player> Players = CurrentWorld.getPlayers();
				for(Player selectedUser : Players){
					selectedUser.hidePlayer(user);
					user.hidePlayer(selectedUser);
				}
			}
		}
		

		
		if(RankLevel == Rank.ConvertRankNameToInt("Developer")){
			String[] parts = user.getName().split("");
			StringBuffer buffer = new StringBuffer();
			for(String s : parts){
			    ChatColor randomColour = getRandomColor(); //You need to do the get random colour part ;)
			    buffer.append(randomColour + "" + ChatColor.BOLD + s);
			}
			String DevDisplay = ChatColor.BOLD + "" + buffer.toString() + ChatColor.RESET;
			user.setDisplayName(ChatColor.BOLD + DevDisplay);
			user.setCustomName(ChatColor.BOLD + DevDisplay);
			user.setPlayerListName(ChatColor.BOLD + DevDisplay);
		}else{
			user.setDisplayName(DisplayName);
			user.setCustomName(DisplayName);
			user.setPlayerListName(DisplayName);
		}

	}
	
	public ChatColor getRandomColor(){
		  ArrayList<ChatColor> ChatColors = new ArrayList<ChatColor>();
		  ChatColors.add(ChatColor.AQUA);
		  ChatColors.add(ChatColor.RED);
		  ChatColors.add(ChatColor.GOLD);
		  ChatColors.add(ChatColor.GREEN);
		  ChatColors.add(ChatColor.LIGHT_PURPLE);
		  ChatColors.add(ChatColor.YELLOW);
		  ChatColors.add(ChatColor.DARK_PURPLE);
		  int randomColor = new Random().nextInt(ChatColors.size());
		  return ChatColors.get(randomColor);
		}
	
	
}
