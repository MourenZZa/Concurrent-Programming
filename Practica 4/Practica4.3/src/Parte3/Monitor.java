package Parte3;

import java.util.List;

public class Monitor {
	private int max = 400;
	private Producto[] stock = new Producto[max];
	private int posP = 0;
	private int posC = 0;
	private int huecos = max;
		
	public synchronized void Producir(List<Producto> incoming) throws InterruptedException {
		//Comprobamos que haya sitio para nuestros productos
		while(huecos < incoming.size()) {
			wait();
		}
		
		for(Producto p : incoming) {
			stock[posP] = p;
			huecos--;
			posP = (posP + 1) % max;
		}
		
		System.out.println("Añadidos " + incoming.size() + " productos");
		
		notifyAll();
	}
	
	public synchronized void Consumir(int outgoing) throws InterruptedException {
		//Comprobamos que haya suficientes productos
		while(max - huecos < outgoing) {
			wait();
		}
		
		for(int i = 0; i < outgoing; ++i) {
			huecos++;
			posC = (posC + 1) % max;
		}
		
		System.out.println("Retirados " + outgoing + " productos");
		
		notifyAll();
	}
		
}
