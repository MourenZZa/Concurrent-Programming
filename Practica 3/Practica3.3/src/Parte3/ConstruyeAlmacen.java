package Parte3;

import java.util.concurrent.Semaphore;

public class ConstruyeAlmacen implements Almacen {
	//Tamaño del almacen 
	private final int tam = 10;
	private Producto[] stock = new Producto[tam];
	
	//  ####### La suma de ambos semáforos debe de ser siempre 10 ######  
	//Para regular cuando los productores pueden colocar su producto en el almacén
		//- 0: No hay sitio en el almacén
		//- 1: Hay sitio en el almacén
	private Semaphore Productores = new Semaphore(tam);
	
	//Para regular cuando los Consumidores pueden retirar un producto del almacén
		//- 0: No hay sitio en el almacén
		//- 1: Hay sitio en el almacén
	private Semaphore Consumidores = new Semaphore(0);

	
	//Posiciones de producción/consumición posP >= posC
	private int posP = 0, posC = 0;
	//Mutex para controlar el acceso a posP
	private Semaphore mutexP = new Semaphore(1);
	//Mutex para controlar el acceso a posC
	private Semaphore mutexC = new Semaphore(1);
			
	
	
	
	public void almacenar(Producto entryP) throws InterruptedException {
		//Ponemos el semaforo de los productores a 0 para que nadie pueda colocar mas objetos en el almacen
		Productores.acquire();
		
		//Cogemos el mutex de los Productores
		mutexP.acquire();
		
		//Colocamos el producto en el almacen
		stock[posP] = entryP;
		System.out.println("Un producto fabricado por " + entryP.get_valor() + " se encuentra en el almacén");
		posP = (posP + 1) % tam;
		
		//Liberamos el mutex de los Productores
		mutexP.release();
		//Ponemos el semáforo de los consumidores a 1 para que se pueda retirar el objeto del almacen
		Consumidores.release();
	}
	
	public Producto extraer() throws InterruptedException{
		
		//Ponemos el semaforo de los Consumidores a 0 para indicar que el almacen esta vacío
		Consumidores.acquire();
		
		//Cogemos el mutex de los Consumidores
		mutexC.acquire();
				
		//Retiramos el producto del almacén
		Producto outgoingP = stock[posC];
		System.out.println("Un producto fabricado por " + outgoingP.get_valor() + " se ha retirado del almacén");
		posC = (posC + 1) % tam;
		
		//Liberamos el mutex de los Consumidores
		mutexC.release();
		//Ponemos el semáforo de los productores a 1 para indicar que hay sitio en el almacén
		Productores.release();
		
		return outgoingP;
	}
	
	
}
