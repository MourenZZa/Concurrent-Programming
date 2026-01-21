package Parte2;

import java.util.ArrayList;
import java.util.List;

public class Main {
	//Número de Hilos
	private static final int n = 15;
	//Número de incrementos
	private static final int num = 10;
	//Variable que modificamos
	private static int v = 0;
	
	//Locks
	private static RompeEmpate lck_rompeEmpate = new RompeEmpate(n);
	//private static Ticket lck_ticket = new Ticket(n);
	//private static Bakery lck_bakery = new Bakery(n);
	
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
			lck_rompeEmpate.coger_lock(j);
			//lck_bakery.coger_lock(j);
			//lck_ticket.coger_lock(j);
			v++;
			lck_rompeEmpate.soltar_lock(j);
			//lck_bakery.soltar_lock(j);
			//lck_ticket.soltar_lock(j);
		}
		
	}
	
	private static void Decrementar(int j) {
		for(int i = 0; i < num; ++i) {
			lck_rompeEmpate.coger_lock(j);
			//lck_bakery.coger_lock(j);
			//lck_ticket.coger_lock(j);
			v--;
			lck_rompeEmpate.soltar_lock(j);
			//lck_bakery.soltar_lock(j);
			//lck_ticket.soltar_lock(j);
		}
		
	}
}
