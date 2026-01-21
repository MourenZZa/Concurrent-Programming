package Parte1;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {
	@SuppressWarnings("resource")
	public static void main(String[] args) throws IOException {
		if(args.length < 1) {
			System.out.println("Error: Es necesario un puerto para establecer la comunicación");
			System.exit(-1);
		}
		
		//args[0] contiene el puerto para la conexión
		int Port = Integer.parseInt(args[0]);
		
		//Canal de comunicación Cliente/Servidor
		ServerSocket serverSck = new ServerSocket(Port);
		
		while(true) {
			//El servidor acepta la petición del cliente y obtiene
			//un nuevo socket vinculado al mismo puerto local
			Socket sck = serverSck.accept();
			
			//Abre un nuevo hilo y lo ejecuta para atender las peticiones del cliente
			Listener l = new Listener(sck);
			l.start();
			
			
		}
	}

}
