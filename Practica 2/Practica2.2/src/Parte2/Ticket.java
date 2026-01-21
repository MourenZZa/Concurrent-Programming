package Parte2;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;

public class Ticket {
	//Turno de cada posición
	private volatile int[] turno;
	//Usamos AtomicInteger para garantizar exclusión mutua
	private volatile AtomicInteger num = new AtomicInteger(0);
	//Turno del siguiente
	private volatile int siguiente = 0;
	
	//Constructor
	public Ticket(int n) {
		this.turno = new int[2*n];
		Arrays.fill(turno, -1);
	}
	
	public void coger_lock(int i) {
		// Coge un número y deja el siguiente preparado
		turno[i] = num.getAndAdd(1);
		// Refrescar
		turno = turno;
		// Espera mientras no sea su turno
		while(turno[i] != siguiente) {}
	}
	
	public void soltar_lock(int i) {
		siguiente++;
	}
}
