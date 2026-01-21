package Parte2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.InetAddress;
import java.net.Socket;

//Clase encargada de la parte de la recepción del fichero en la comunicación peer to peer.
//El usuario que quiere descargar el fichero la utiliza para recibirlo 
public class Receiver extends Thread{
	private InetAddress IP_Address;
	private int Port;
	
	Receiver(InetAddress IP_Address, int Port){
		this.IP_Address = IP_Address;
		this.Port = Port;
	}
	
	public void run() {
		
		try {
			//Canal de comunicación con el Emisor
			Socket sck = new Socket(IP_Address, Port);
			
			//Flujo lectura
			BufferedReader reader = new BufferedReader(new InputStreamReader(sck.getInputStream()));
					
					
			String File = "", line = reader.readLine();
			while(!line.contentEquals("EOF")) {
				File += line + '\n';
				line = reader.readLine();
			}
			
			System.out.println("Nuevo fichero recibido:\n");
			System.out.println(File);
					
			reader.close();
			sck.close();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
				
		
	}
	
}
