package Parte2;

import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicInteger;

// Adaptado al algoritmo del ticket 
public class PortCheckerMonitor {
	private int max = 1000000;
	private int[] Ports = new int[max];
	//Indican respectivamente la posición del ultimo puerto liberado y asignado
	private int posPortProducer = 0, posPortConsumer = 0;
	
	
	//Mapa con el turno de cada usuario
	private volatile Map<String, Integer> turn = new TreeMap<>();
	//Usamos AtomicInteger para garantizar exclusión mutua
	private volatile AtomicInteger num = new AtomicInteger(0);
	//Turno del siguiente
	private volatile int next = 0;
	
	PortCheckerMonitor(){
		//Inicializamos el array con los puertos disponibles
		for(int i = 0; i < max; ++i) {
			Ports[i] = i;
		}
	}
	
	
	//Empezamos a dar puertos desde 8080 hasta 1008080
	public int acquirePort(String id) throws InterruptedException {
		// Coge un número y deja el siguiente preparado
		turn.put(id, num.getAndAdd(1));
		// Refrescar
		turn = turn;
		// Espera mientras no sea su turno
		while(turn.get(id) != next);
		
		//Tomamos un puerto disponible para asignarlo
		int assignedPort = Ports[posPortConsumer];
		posPortConsumer = (posPortConsumer + 1) % max;
		
		return assignedPort + 8080;
	}
	
	public void releasePort(int p) throws InterruptedException {
		//Liberamos el puerto utilizado y lo volvemos a dejar disponible 
		Ports[posPortProducer] = p;
		posPortProducer = (posPortProducer + 1) % max;
		
		next++;
	}
}
