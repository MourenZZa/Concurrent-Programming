package Parte1;

import java.util.ArrayList;
import java.util.List;

public class Main {
	//Numero Hilos
	private static int N = 10000;
	
	public static void main(String[] args) throws InterruptedException {
		//Lista de hilos
		List<Thread> thrds = new ArrayList<>();
		
		Monitor m = new Monitor();
		
		//Creamos y ejecutamos los hilos que incrementan la variable
		for(int i = 0; i < N; ++i) {
			thrds.add(new Thread(()->m.Incrementar()));
			thrds.get(i).start();
		}
				
		//Creamos y ejecutamos los hilos que decrementan la variable
		for(int i = N; i < 2*N; ++i) {
			thrds.add(new Thread(()->m.Decrementar()));
			thrds.get(i).start();
		}
				
		//Esperamos a que terminen de ejecutarse los hilos
		for(int i = 0; i < 2*N; ++i) {
			thrds.get(i).join();
		}
				
		System.out.println("Todos los hilos han sido ejecutados");
		System.out.println("v = " + m.get_v());
	}
	

}
