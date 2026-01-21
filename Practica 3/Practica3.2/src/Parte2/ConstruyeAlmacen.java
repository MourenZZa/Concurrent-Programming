package Parte2;

import java.util.concurrent.Semaphore;

public class ConstruyeAlmacen implements Almacen {
	//Para regular cuando los productores pueden colocar su producto en el almacén
		//- 0: No hay sitio en el almacén
		//- 1: Hay sitio en el almacén
	private Semaphore Productores = new Semaphore(1);
	
	//Para regular cuando los Consumidores pueden retirar un producto del almacén
		//- 0: No hay sitio en el almacén
		//- 1: Hay sitio en el almacén
	private Semaphore Consumidores = new Semaphore(0);

	//La suma de ambos semáforos debe de ser siempre 1
	
	private Producto stock;
	
	public void almacenar(Producto p) throws InterruptedException {
		//Ponemos el semaforo de los productores a 0 para que nadie pueda colocar mas objetos en el almacen
		Productores.acquire();
		
		//Colocamos el producto en el almacen
		stock = p;
		System.out.println("El producto " + p.get_valor() + " se encuentra en el almacén");
		
		//Ponemos el semáforo de los consumidores a 1 para que se pueda retirar el objeto del almacen
		Consumidores.release();
		
	}
	
	public Producto extraer() throws InterruptedException{
		//Ponemos el semaforo de los Consumidores a 0 para indicar que el almacen esta vacío
		Consumidores.acquire();
		
		//Retiramos el producto del almacén
		Producto p = stock;
		System.out.println("El producto " + p.get_valor() + " se ha retirado del almacén");
		
		//Ponemos el semáforo de los productores a 1 para indicar que hay sitio en el almacén
		Productores.release();
		
		return p;
	}
	
	
}
