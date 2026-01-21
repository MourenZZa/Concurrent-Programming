package Parte4;

import java.util.List;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;


public class Monitor {
	private int max = 400;
	private Producto[] stock = new Producto[max];
	private int posP = 0, posC = 0;
	private int huecos = max;
	
	private final Lock Cerrojo = new ReentrantLock();
	private final Condition waitP = Cerrojo.newCondition();
	private final Condition waitC = Cerrojo.newCondition();
	
		
	public void Producir(List<Producto> incoming) throws InterruptedException {
		// Cogemos el cerrojo
		Cerrojo.lock();
		
		//Comprobamos que haya sitio para nuestros productos
		while(huecos < incoming.size()) {
			waitP.await();
		}
		
		for(Producto p : incoming) {
			stock[posP] = p;
			posP = (posP + 1) % max;
			huecos--;
		}
		
		System.out.println("Añadidos " + incoming.size() + " productos");
		
		//Avisamos de que han llegado nuevos productos
		waitC.signalAll();
		//Liberamos el cerrojo
		Cerrojo.unlock();
	}
	
	public void Consumir(int outgoing) throws InterruptedException {
		// Cogemos el cerrojo
		Cerrojo.lock();
		
		//Comprobamos que haya suficientes productos
		while(max - huecos < outgoing) {
			waitC.await();
		}
		
		for(int i = 0; i < outgoing; ++i) {
			huecos++;
			posC = (posC + 1) % max;
		}
		
		System.out.println("Retirados " + outgoing + " productos");
		
		//Avisamos de que hay nuevos huecos 
		waitP.signalAll();
		// Liberamos el cerrojo
		Cerrojo.unlock();
	}
		
}

