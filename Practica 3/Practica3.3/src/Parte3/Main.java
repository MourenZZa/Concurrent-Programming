package Parte3;

import java.util.ArrayList;
import java.util.List;

public class Main {
	//Num Hilos
	private static final int N = 10;
	//Almacén
	private static Almacen alm = new ConstruyeAlmacen();
	
	@SuppressWarnings("static-access")
	public static void main(String[] args) throws InterruptedException {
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
	
	//Cada productor identifica su producto con su identificador id
	private static void Productor(int id) {
		while(true) {
			try {
				alm.almacenar(new Producto(id));
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	}
	
	private static void Consumidor() {
		while(true) {
			try {
				alm.extraer();
			} catch(InterruptedException e) {
				e.printStackTrace();
			}
		}
	}
	
	
}
