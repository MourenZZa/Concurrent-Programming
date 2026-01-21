package Parte2;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

//Clase encargada de la parte del envio en la comunicación peer to peer.
//El dueño del fichero solicitado la utiliza para realizar el envío 

public class Sender extends Thread {
	private int Port;
	private String Filename;
	
	Sender(int Port, String Filename){
		this.Port = Port;
		this.Filename = Filename;
	}
	
	public void run() {
		try {
			//El receptor establece la comunicación
			ServerSocket s = new ServerSocket(Port);
			Socket sck = s.accept();
			
			PrintWriter writer = new PrintWriter(sck.getOutputStream(), true);
			//Creamos un flujo de lectura para el fichero 
			BufferedReader FileReader = new BufferedReader(new InputStreamReader(new FileInputStream(Filename)));
			
			String File = "", line;
			while((line = FileReader.readLine()) != null) {
				File += line + '\n';
			}
			
			//Final de archivo
			File += "EOF";
			
			writer.println(File);
			
			s.close();
			sck.close();
			writer.close();
			FileReader.close();
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
