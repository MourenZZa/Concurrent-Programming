package Parte1;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Semaphore;

public class Main {
	
	//Numero de Hilos
	private static final int n = 10000;
	//Numero de incrementos
	private static final int num = 100;
	//Variable que incrementamos
	private static int v = 0;
	//Semáforo
	private static Semaphore sem = new Semaphore(1);
	
	public static void main(String[] args) throws InterruptedException {
		//Lista de hilos
		List<Thread> thrds = new ArrayList<>();
				
		//Creamos y ejecutamos los hilos que incrementan la variable
		for(int i = 0; i < n; ++i) {
			int k = i;
			thrds.add(new Thread(()->Incrementar(k)));
			thrds.get(i).start();
		}
				
		//Creamos y ejecutamos los hilos que decrementan la variable
		for(int i = n; i < 2*n; ++i) {
			int k = i;
			thrds.add(new Thread(()->Decrementar(k)));
			thrds.get(i).start();
		}
				
		//Esperamos a que terminen de ejecutarse los hilos
		for(int i = 0; i < 2*n; ++i) {
			thrds.get(i).join();
		}
				
		System.out.println("Todos los hilos han sido ejecutados");
		System.out.println("v = " + v);
		
	}
	
	private static void Incrementar(int j) {
		for(int i = 0; i < num; ++i) {
			try { 
				//Restamos 1 y cogemos el semáforo
				sem.acquire();
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			v++;
			//Sumo 1 y suelto el semáforo
			sem.release();
		}
	}
	
	private static void Decrementar(int j) {
		for(int i = 0; i < num; ++i) {
			try {
				//Restamos 1 y cogemos el semáforo
				sem.acquire();
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			v--;
			//Sumo 1 y suelto el semáforo
			sem.release();
		}
	}
	
	
	
}
