package Parte2;

import java.util.Arrays;

public class RompeEmpate {
	//Número de hilos
	private static int n;
	//Etapa en la que se encuentra el hilo i
	private static volatile int[] in;
	//Quién fue el último en llegar en la etapa i
	private static volatile int[] last;
	
	//Constructor
	public RompeEmpate(int n) {
		RompeEmpate.n = n;
		in = new int[2*n];
		last = new int[2*n];
		Arrays.fill(in, -1);
		Arrays.fill(last, -1);
	}
	
	//i-> Proceso j-> Etapa
	public void coger_lock(int i) {
		for(int j = 0; j < 2*n; ++j) {
			//El hilo i se encuentra en la etapa j
			in[i] = j;
			//Refrescar
			in = in;
			//i ha sido el último en llegar a la etapa j
			last[j] = i;
			//Refrescar
			last = last;
			
			//Para cada proceso k
			for(int k = 0; k < 2*n; ++k) {
				//Comprobamos los hilos distintos
				if(k != i) {
					//Si k está por delante de mi y soy el último de mi etapa espero
					while(in[k] >= in[i] && last[j] == i) {}
				}
			}
		}	
	}
	
	public void soltar_lock(int i) {
		in[i] = -1;
		in = in;
	}
	
	
}
