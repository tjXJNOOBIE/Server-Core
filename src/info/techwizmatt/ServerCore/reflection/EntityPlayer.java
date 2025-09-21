package info.techwizmatt.ServerCore.reflection;

import info.techwizmatt.ServerCore.extra.Reflection;

public class EntityPlayer {

	public static Class<?> GetEntityPlayer(){
		Class<?> EntityPlayer = Reflection.getNMSClass("EntityPlayer");
		return EntityPlayer;
	}

	
}
