package Parte3;

import java.util.ArrayList;
import java.util.List;

public class Main {
	//Tamaño de la matriz
	private static final int n = 3;
	//Matrices
	private static List<List<Integer>> A = new ArrayList<>();
	private static List<List<Integer>> B = new ArrayList<>();
	private static List<List<Integer>> C = new ArrayList<>();
	
	public static void main(String[] args) {
		//Lista de Hilos
		List<Thread> thrds = new ArrayList<>();
		
		// Inicialización
		for(int i = 0; i < n; i++) {
			A.add(new ArrayList<>());
			B.add(new ArrayList<>());
			C.add(new ArrayList<>());
			
			for(int j = 0; j < n; j++) {
				A.get(i).add(2);
				B.get(i).add(1);
				C.get(i).add(0);
			}
		}
		
		//Creamos y ejecutamos los hilos
		for(int i = 0; i < n; i++) {
			int j = i;
			thrds.add(new Thread(()->multiplicarF(j)));
			thrds.get(i).start();	
		}
		
		System.out.println("Todos los hilos han sido ejecutados");
		System.out.println("Resultado de la multiplicación:");
		
		for(int i = 0; i < n; ++i) {
			for(int j = 0; j < n; ++j) {
				System.out.print(C.get(i).get(j) + " ");
			}
			System.out.println();
		}
		
		
	}
	
	//Multiplicamos la iésima fila de la matriz A por las columnas de B 
	private static void multiplicarF(int i) {
		int aux;
		
		for(int j = 0; j < n; j++) {
			aux = 0;
			for(int k = 0; k < n; k++) {
				aux += A.get(i).get(k) * B.get(k).get(j);
			}
			C.get(i).set(j, aux);
		}
	}
}
