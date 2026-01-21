package Parte1;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class Listener extends Thread{
	//Canal de comunicación cliente
	private Socket sck;
	
	public Listener(Socket sck) {
		super();
		this.sck = sck;
	}
	
	public void run() {
		//Flujos lectura/escritura
		try {
			BufferedReader reader = new BufferedReader(new InputStreamReader(sck.getInputStream()));
			PrintWriter writer = new PrintWriter(sck.getOutputStream(), true);
			
			//Comprobamos que fichero quiere leer el cliente
			String Filename = reader.readLine();
			System.out.println("Solicitud de lectura del fichero " + Filename + " recibida");
			
			//Creamos un flujo de lectura para el fichero 
			BufferedReader FileReader = new BufferedReader(new InputStreamReader(new FileInputStream(Filename)));
			
			String File = "", line;
			while((line = FileReader.readLine()) != null) {
				File += line + '\n';
			}
			
			//Final de archivo
			File += "EOF";
			
			writer.println(File);
			System.out.println("Fichero " + Filename + " enviado");
			
			writer.close();
			reader.close();
			FileReader.close();
			
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		
		
		
		
	}
}
