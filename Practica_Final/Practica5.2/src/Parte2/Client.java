// Santiago Mourenza Rivero

package Parte2;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.InetAddress;
import java.net.Socket;
import java.net.UnknownHostException;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;


public class Client {

	public static void main(String[] args) throws UnknownHostException, IOException, InterruptedException {
		if(args.length < 1) {
			System.out.println("Error: Es necesario un puerto para establecer la comunicaci�n");
			System.exit(-1);
		}
		
		//args[0] contiene el puerto para la conexi�n
		int Port = Integer.parseInt(args[0]);
		
		System.out.println("Nombre de Usuario:");
		
		//Flujo de entrada
		Scanner s = new java.util.Scanner(System.in);
		String Username = s.nextLine();
		
		//Iniciamos la ejecuci�n del cliente
		Init(Port, Username, InetAddress.getLocalHost());
		
		s.close();
	}
	
	@SuppressWarnings("resource")
	private static void Init(int Port, String Username, InetAddress IP_Address) throws IOException, InterruptedException {
		//Canal de comunicaci�n Cliente/ServerListener utilizando la IP de la m�quina
		Socket sck = new Socket(InetAddress.getLocalHost(), Port);
		
		//Flujos lectura/escritura
		ObjectOutputStream writer = new ObjectOutputStream(sck.getOutputStream());
		ObjectInputStream reader = new ObjectInputStream(sck.getInputStream());
		
		//Creamos y lanzamos el Oyente Servidor
		ServerListener listener = new ServerListener(reader,writer,Username,IP_Address);
		listener.start();
		
		// ******  Solicitamos los ficheros ****** 
		// Los ficheros introducidos en un inicio de sesi�n anterior durante la ejecuci�n del mismo
		// servidor o los que ya se encuentran en el fichero database.txt no es necesario volver 
		// a introducirlos
		System.out.println("Introduce los ficheros que ser�n visibles al resto de usuarios");
		System.out.println("Nota: los nombres deben de estar en una linea y separados por espacios");
		
		Scanner sc = new Scanner(System.in);
		List<String> Filenames = Arrays.asList(sc.nextLine().split(" "));
		
		System.out.println("Iniciando sesi�n...");
		Thread.sleep(1500);
		
		//Enviamos la petici�n de Inicio de sesi�n
		writer.writeObject(new Login_Message(Username, "ClientListener", Filenames));
		Thread.sleep(500);
		
		System.out.println();  
		System.out.println("+-------------------------------------------------------------------+"); 
		System.out.println("|    ::::::    ::::::  ::::::    ::    ::   ::::::   ::::::         |"); 
		System.out.println("|   :+:  :+:  :+:      +:   :+   +:    :+  :+:       +:   :+        |"); 
		System.out.println("|   +:+       +:+      :+   +:   :+    +:  +:+       :+   +:        |"); 
		System.out.println("|   +#+:+#+   +#+#+#+  #+#+#+     #    #   +#+#+#+   #+#+#+         |"); 
	    System.out.println("|        #+#  #+#      +#+#+      +#  #+   #+#       +#+#+          |"); 
	    System.out.println("|   ###  ###  ###      ##  #+      #  #    ###       ##  #+         |"); 
	    System.out.println("|    ######    ######  ##   ###     ##      ######   ##   ###  v1.1 |");
	    System.out.println("*-------------------------------------------------------------------*"); 
	    System.out.println();
		
		System.out.println(" 0 -> Usuarios registrados y ficheros compartidos");
		System.out.println(" 1 -> Descargar ficheros");
		System.out.println(" 2 -> Cerrar sesi�n");
		System.out.println();
		
		boolean exit = false;
		while(!exit) {
			String choice = sc.nextLine();
			switch(choice) {
				case "0": //Pedir usuarios registrados
					writer.writeObject(new UsersRequest_Message(Username,"ClientListener"));
					break;
				case "1": //Descargar fichero
					System.out.println("Nombre del Fichero:");
					String Filename = sc.nextLine();
					writer.writeObject(new FileRequest_Message(Username, "ClientListener", Filename));
					break;
				case "2": //Cerrar sesi�n
					writer.writeObject(new Logout_Message(Username, "ClientListener"));
					exit = true;
					break;
				default:
					System.out.println("Opci�n incorrecta");
			}
		}
	}
}
