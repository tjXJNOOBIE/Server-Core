package Usage;

import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;
import java.text.DecimalFormat;

import org.bukkit.Bukkit;


import info.techwizmatt.ServerCore.Main;
import info.techwizmatt.ServerCore.SqlDB.DatabaseCore;
import info.techwizmatt.ServerCore.extra.CommandSenderTPS;
import info.techwizmatt.ServerCore.extra.javasysmon.JavaSysMon;

public class Data {
	
	public static String executeCommand(String command) {

		StringBuffer output = new StringBuffer();

		Process p;
		try {
			p = Runtime.getRuntime().exec(command);
			p.waitFor();
			BufferedReader reader =
                            new BufferedReader(new InputStreamReader(p.getInputStream()));

                        String line = "";
			while ((line = reader.readLine())!= null) {
				output.append(line + "\n");
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return output.toString();

	}
	
	public static double GetCPUusage(int pid){
		String Results = executeCommand("ps -p "+pid+" -o %cpu");
		Results = Results.replaceAll("[^\\d.]", "");
		double cpuUsage = Double.parseDouble(Results);
	
		return cpuUsage;
	}
	
	public static Double GetMemUsage(){
		Runtime runtime = Runtime.getRuntime(); 
		long freeMemory = runtime.freeMemory();
		long MaxMemory = runtime.maxMemory();
		double Percentage = ((double)freeMemory / MaxMemory) * 100;
		Percentage = Double.parseDouble(new DecimalFormat("##.##").format(Percentage));
		
		return Percentage;
	}
	
	
	public static double GetBukkitTPS(){
		Bukkit.dispatchCommand(new CommandSenderTPS(), "tps");
		return Main.CurrentTPS;
	}
	
	public static int getPID(JavaSysMon monitor){
		int CurrentPID = monitor.currentPid();
		return CurrentPID;
	}
	
	public static int getServerPort(){
		return Bukkit.getServer().getPort();
	}
	
	public static int getPlayerCount(){
		return Bukkit.getOnlinePlayers().size();
	}
	
	public static double trimDouble(double Value){
		double divSum = Double.parseDouble(String.format(("%.3f"),(double) Value)) ;
		return divSum;
	}

	public static void updateStats(JavaSysMon mon){
		
		String serverDir = Main.CorePluginCall.getServer().getWorldContainer().getAbsolutePath().replaceAll("\\.","");
		DatabaseCore.executeUpdate("UPDATE `Servers` SET `Directory`='"+serverDir+"',`TPS`="+GetBukkitTPS()+",`CPU`="+GetCPUusage(mon.currentPid())+",`MEM`="+GetMemUsage()+",`currentPid`="+getPID(mon)+",`PlayerCount`="+getPlayerCount()+" WHERE `ServerPort` = " + getServerPort() );
	} 
	
	public static void ServerStop(){
		DatabaseCore.executeUpdate("UPDATE `Servers` SET `TPS`=20,`CPU`=0,`MEM`=0,`currentPid`=0,`PlayerCount`=0 WHERE `ServerPort` = " + getServerPort() );
		
	}
	
	public static int RunUpdater(){
		
	return Bukkit.getScheduler().scheduleSyncRepeatingTask(Main.CorePluginCall, new Runnable() {
		
		@Override
		public void run() {
			JavaSysMon mon = new JavaSysMon();
			Bukkit.getLogger().info("Updating Server Usage for Server " + getPID(mon) );
			Bukkit.getLogger().info("CPU: " + GetCPUusage(mon.currentPid()) + " MEM: " + GetMemUsage() + " TPS: " + GetBukkitTPS() + "#Players: " + getPlayerCount() + " --;");
			updateStats(mon);
			
			
			
		}
	},1L , 1200L);
	}
	
	public static void StopUpdater(int SchedulingID){
		Bukkit.getScheduler().cancelTask(SchedulingID);
	}
	
	
}
