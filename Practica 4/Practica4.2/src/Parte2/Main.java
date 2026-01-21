package Parte2;

import java.util.ArrayList;
import java.util.List;


public class Main {
	//Numero de Hilos
	private static final int N = 10;
	private static Monitor m = new Monitor();
	
	public static void main(String[] args) throws InterruptedException{
		//Lista de hilos
		List<Thread> thrds = new ArrayList<>();
		
		//Creamos y ejecutamos los hilos productores
		for(int i = 0; i < N; ++i) {
			int k = i;
			thrds.add(new Thread(()->Productor(k)));
			thrds.get(i).start();
		}
								
		//Creamos y ejecutamos los hilos consumidores
		for(int i = N; i < 2*N; ++i) {
			thrds.add(new Thread(()->Consumidor()));
			thrds.get(i).start();
		}
	}
	
	//Cada productor identifica el valor que produce con su identificador id
		private static void Productor(int id) {
			while(true) {
				try {
					m.Producir(new Producto(id));
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
			}
		}
		
		private static void Consumidor() {
			while(true) {
				try {
					m.Consumir();
				} catch(InterruptedException e) {
					e.printStackTrace();
				}
			}
		}
	
	
	
}
