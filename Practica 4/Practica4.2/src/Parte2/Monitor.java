package Parte2;

public class Monitor {
	private int max = 10;
	private Producto[] buff = new Producto[max];
	private int posP,posC;
	private int huecos = max;
	
	public synchronized void Producir(Producto p) throws InterruptedException{
		//Comprobamos si hay sitio
		while(huecos == 0){
			wait();
		}
		buff[posP] = p;
		System.out.println("El producto " + p.get_valor() + " ha sido producido");
		
		huecos--;
		posP = (posP + 1) % max;
		
		//Despertamos a los hilos 
		notifyAll();
	}
	
	public synchronized void Consumir() throws InterruptedException {
		//Comprobamos si hay productos
		while(huecos == max) {
			wait();
		}
		
		Producto outgoingP = buff[posC];
		System.out.println("El producto " + outgoingP.get_valor() + " ha sido consumido");
		
		huecos++;
		posC = (posC + 1) % max;
		
		//Despertamos a los hilos 
		notifyAll();
	}

}
