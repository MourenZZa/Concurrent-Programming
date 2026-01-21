package Parte2;

import java.util.ArrayList;
import java.util.List;

public class Main {

	//Nº hilos
	private static final int M = 5000;
	//Nº sumandos
	private static final int N = 50000;
	//Variable que vamos a modificar
	private static int v = 0;
	
	public static void main(String[] args) throws InterruptedException {
		// Lista de Hilos
		List<Thread> thrd = new ArrayList<>();
		
		// Creamos y ejecutamos los hilos que incrementan la variable
		for(int i = 0; i < M; ++i) {
			thrd.add(new Thread(()->incrementar()));
			thrd.get(i).start();
		}
		
		
		//Creamos y ejecutamos los hilos que decrementan la variable
		for(int i = M; i < 2*M; ++i) {
			thrd.add(new Thread(()->decrementar()));
			thrd.get(i).start();
		}
		
		
		// Esperamos a que los hilos finalicen su ejecución
		for(int i = 0; i < 2*M; ++i) {
			thrd.get(i).join();
		}
		
		System.out.println("Todos los hilos han sido ejecutados");
		System.out.println("valor: " + v);
	}
	
	private static void incrementar(){
		for(int i = 0; i < N; ++i) {
			v++;
		}
	}
	
	private static void decrementar(){
		for(int i = 0; i < N; ++i) {
			v--;
		}
	}
}
