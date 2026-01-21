package Parte1;

public class Main {

	//Número de incrementos y decrementos
	private static final int n = 10000;
	//Variable que modificamos
	private static int v = 0;
	
	//Variables para indicar si el hilo quiere entrar en la SC
	private volatile static boolean in1 = false;
	private volatile static boolean in2 = false;
	
	//Algoritmo rompe-empate(se espera el último en llegar)
	private volatile static int last = 1;
	
	public static void main(String[] args) throws InterruptedException {
		// Creamos y ejecutamos los hilos
		Thread thrd1 = new Thread(()->incrementar());
		Thread thrd2 = new Thread(()->decrementar());
		
		//Esperamos a que finalice la ejecución de los hilos
		thrd1.join();
		thrd2.join();
		
		System.out.println("Todos los hilos han sido ejecutados");
		System.out.println("v = " + v);
	}
	
	private static void incrementar() {
		for(int i = 0; i < n; ++i) {
			in1 = true; //thrd1 quiere entrar a la SC
			last = 1;   //thrd1 es el último en llegar
			
			/*
             Mientras thrd2 quiera entrar en la SC y
			 thrd1 sea el último en llegar, thrd1 espera 
			*/
			
			while(in2 && last == 1) {}
			v++;
			
			//thrd1 sale de la sección crítica
			in1 = false;
		}
	}
	
	private static void decrementar() {
		for(int i = 0; i < n; ++i) {
			in2 = true; //thrd2 quiere entrar a la SC
			last = 2;   //thrd2 es el último en llegar
			
			/*
             Mientras thrd1 quiera entrar en la SC y
			 thrd2 sea el último en llegar, thrd2 espera 
			*/
			
			while(in1 && last == 1) {}
			v--;
			
			//thrd2 sale de la sección crítica
			in2 = false;
		}
	}
}
