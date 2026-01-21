package Parte4;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Main {
	//Numero de Hilos
	private static final int N = 100;
	//Monitor
	private static Monitor m = new Monitor();
		
	public static void main(String[] args) throws InterruptedException, IOException {
		//Lista de hilos
		List<Thread> thrds = new ArrayList<>();
			
		//Creamos y ejecutamos los hilos productores
		for(int i = 0; i < N; ++i) {
			int k = i;
			thrds.add(new Thread(()->Productor(k + 1)));
			thrds.get(i).start();
		}
									
		//Creamos y ejecutamos los hilos consumidores
		for(int i = N; i < 2*N; ++i) {
			int k = i - N;
			thrds.add(new Thread(()->Consumidor(k + 1)));
			thrds.get(i).start();
		}
	}
		
		//Cada productor identifica el valor que produce con su identificador id
		private static void Productor(int id) {
			while(true) {
				try {
					//Cada productor introduce tantos productos como su identificador
					List<Producto> incoming = new ArrayList<>();
					for(int i = 0; i < id; ++i) {
						incoming.add(new Producto(id));
					}
					m.Producir(incoming);
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
			}
		}
				
		private static void Consumidor(int id) {
			while(true) {
				try {
					//Cada consumidor consume tantos productos como su identificador
					m.Consumir(id);
				} catch(InterruptedException e) {
					e.printStackTrace();
				}
			}
		}
}
