package Parte2;

import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

//Monitor encargado de la gestión de los usuarios conectados
//Adaptado a la solución del problema Readers/Writers usando monitores
public class UsersMonitor {
	//Mapa de usuarios conectados
	private Map<String, ObjectOutputStream> userOutputMap = new TreeMap<>();
	
	// Numero de lectores/escritores
	private int nr = 0;
	private int nw = 0;
	
	
	//Indica si un usuario esta conectado
	boolean isConected(String u) throws InterruptedException {
		requestRead();
		boolean isConected = userOutputMap.containsKey(u);
		releaseRead();

		return isConected;
	}
	
	//Devuelve el flujo de salida de un usuario
	ObjectOutputStream outflow(String u) throws InterruptedException {
		requestRead();
		ObjectOutputStream outflow =  userOutputMap.get(u);
		releaseRead();
		
		return outflow;
	}
		
	//Devuelve una lista con todos los usuarios conectados
	List<String> usersList() throws InterruptedException{
		List<String> list = new ArrayList<>();
		
		requestRead();
		for(String u : userOutputMap.keySet())
			list.add(u);
		releaseRead();
			
		return list;
	}
	
	//Añade un nuevo usuario conectado
	synchronized void addUser(String u, ObjectOutputStream w) throws InterruptedException {
		requestWrite();
		userOutputMap.put(u, w);
		releaseWrite();
	}
	
	//Elimina un usuario que ha sido desconectado
	synchronized void removeUser(String u) throws InterruptedException {
		requestWrite();
		userOutputMap.remove(u);
		releaseWrite();
	}
	
	
	//Request/Release Methods
	private synchronized void requestRead() throws InterruptedException {
		while(nw > 0) wait();
		nr++;
	} 
	
	private synchronized void releaseRead() {
		nr--;
		if(nr == 0) notify();
	}
	
	private void requestWrite() throws InterruptedException {
		while(nr > 0 || nw > 0) wait();
		nw++;
	} 
	
	private void releaseWrite() throws InterruptedException {
		nw--;
		notify();
	} 
	
	
}
