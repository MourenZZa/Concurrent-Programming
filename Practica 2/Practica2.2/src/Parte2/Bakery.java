package Parte2;


import java.util.Arrays;



public class Bakery {
	// array con el turno de cada posición
		private volatile int[] turno;
		// Número de hilos
		private volatile int n;
		
		// Constructor
		public Bakery(int n) {
			this.n = n;
			turno = new int[2*n];
			Arrays.fill(turno, -1);
		}
		
		public void coger_lock(int i) {
			// El hilo i quiere acceder
			turno[i] = 0;
			turno = turno;
			
			//Cogemos el siguiente turno
			turno[i] = Arrays.stream(turno).max().getAsInt() + 1;
			turno = turno;
			// para cada proceso
			for(int j = 0; j < 2*n; ++j) {
				// //Para cada proceso j
				if(j != i) {
					// si dos o más hilos tienen el mismo número de turno, tiene 
					// más prioridad el hilo que tenga el identificador con un número más bajo
					
					while(turno[j] != -1 && 
							mayor(new Pair<Integer, Integer>(turno[i], i), new Pair<Integer, Integer>(turno[j], j))) {}
				}
			}
		}
		
		public void soltar_lock(int i) {
			turno[i] = -1;
			turno = turno;
		}
		
		private boolean mayor(Pair<Integer, Integer> p1, Pair<Integer, Integer> p2) {
			return ((p1.getFirst() > p2.getFirst() || (p1.getFirst() == p2.getFirst() && p1.getSecond() > p2.getSecond())));
		}
}
