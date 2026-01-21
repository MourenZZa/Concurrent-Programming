package Parte1;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.List;

public class Main {

	//N hilos
	private static final int N = 10;
	//Tiempo T
	private static final int T = 1500;
	
	public static void main(String[] args) throws InterruptedException {
		List<Thread> Hilos = new ArrayList<>();
		
		for(int i = 0; i < N; ++i) {
			Hilos.add(new Thread(()->Run()));
			Hilos.get(i).start();
		}
		
		for(int i=0; i<N; ++i) {
			Hilos.get(i).join();
		}
		
		System.out.println("Todos los Threads han terminado");
	}
	
	private static void Run() {
		Thread HiloActual = Thread.currentThread();
		System.out.println("Abriendo hilo " + HiloActual.getId());
		
		try {
			Thread.sleep(T);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		
		System.out.println("Cerrando hilo " + HiloActual.getId());
		
	}
	
}
