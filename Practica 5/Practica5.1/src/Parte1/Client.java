package Parte1;

import java.util.Scanner;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.InetAddress;
import java.net.Socket;
import java.net.UnknownHostException;
import java.io.BufferedReader;

public class Client {
	
	
	public static void main(String[] args) throws UnknownHostException, IOException {
		
		if(args.length < 1) {
			System.out.println("Error: Es necesario un puerto para establecer la comunicación");
			System.exit(-1);
		}
		
		//args[0] contiene el puerto para la conexión
		int Port = Integer.parseInt(args[0]);
		
		System.out.println("Nombre del fichero:");
		
		//Flujo de entrada
		Scanner s = new java.util.Scanner(System.in);
		String Filename = s.nextLine();
		
		//Canal de comunicación Cliente/Servidor utilizando la IP de la máquina
		Socket sck = new Socket(InetAddress.getLocalHost(), Port);
		
		//Flujos lectura/escritura
		BufferedReader reader = new BufferedReader(new InputStreamReader(sck.getInputStream()));
		PrintWriter writer = new PrintWriter(sck.getOutputStream(), true);
		
		//Solicitamos el fichero
		System.out.println("Solicitud de lectura del fichero " + Filename + " enviada");
		writer.println(Filename);
		
		String File = "", line = reader.readLine();
		while(!line.contentEquals("EOF")) {
			File += line + '\n';
			line = reader.readLine();
		}
		System.out.println("Mostrando contenido de " + Filename);
		System.out.println(File);
		
		writer.close();
		reader.close();
		sck.close();
		s.close();
	}
	
}
