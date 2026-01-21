package Parte2;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.InetAddress;
import java.util.List;
import java.util.Map;

//Clase para escuchar los mensajes que el servidor manda al cliente
public class ServerListener extends Thread {
	private ObjectInputStream reader;
	private ObjectOutputStream writer;
	private String Username;
    InetAddress IP_Address;
	
	ServerListener(ObjectInputStream reader, ObjectOutputStream writer, String Username, InetAddress IP_Address) {
		super();
		this.reader = reader;
		this.writer = writer;
		this.Username = Username;
		this.IP_Address = IP_Address;
	}
	
	public void run() {
		boolean exit = false;
		while(!exit) {
			try {
				//Comprobamos constantemente si el servidor ha mandado algún mensaje
				Message m = (Message) reader.readObject();
				switch(m.getType()) {
				
				case 0: //Logout
					System.out.println("Sesión cerrada exitosamente"); 
					System.exit(0);
					break;
					
				case 201: //Login
					System.out.println("Sesión iniciada exitosamente");
					System.out.println("¡Nos alegra volver a verte " + Username + "!");
					break;
					
				case 203: //Send File
					//El servidor nos ha avisado de que alguien quiere descargar nuestro archivo
					SendFile_Message sf_M = (SendFile_Message) m;
					
					//Enviamos el archivo
					Sender s = new Sender(sf_M.get_Port(), sf_M.get_Filename());
					s.start();
					
					//Avisamos al servidor de que ya lo hemos enviado
					writer.writeObject(new RequestedFileSent_Message("ServerListener", sf_M.get_Origin(), IP_Address, sf_M.get_Port()));
					System.out.println("Tu fichero " + sf_M.get_Filename() + " ha sido descargado por otro usuario");
					break;
				
				case 205: //Users Request
					//El servidor nos devuelve un mapa de usuarios registrados y sus ficheros y lo mostramos
					SucessfulUsersRequest_Message sur_M = (SucessfulUsersRequest_Message) m;
					
					Map<String, List<String>> userFiles = sur_M.get_UserFiles();
					
					if(userFiles.isEmpty())
						System.out.println("No hay usuarios registrados actualmente");
					else {
						String leftAlignFormat = "| %-15s | %-34s |%n";
						int i = 0;

						System.out.format("+-----------------+------------------------------------+%n");
						System.out.format("| Username        | Ficheros                           |%n");
						System.out.format("+-----------------+------------------------------------+%n");
						for (String u : userFiles.keySet()) {
							for(String Filename: userFiles.get(u)) {
								if(i == 0 && !Filename.equals("")) {
									System.out.format(leftAlignFormat, u, Filename);
									i++;
								}
								else if(i == 1 && Filename.equals("")) continue;
								else if(i == 1) System.out.format(leftAlignFormat, " ", Filename);
							}	
							if(i == 0) System.out.format(leftAlignFormat, u, " ");
							i = 0;
							System.out.format(leftAlignFormat, " ", " ");
						}
						System.out.format("+-----------------+------------------------------------+%n");
					}
					break;
					
				case 207: //Requested File Ready
					//El archivo solicitado ha sido enviado por su dueño
					RequestedFileReady_Message rti_M = (RequestedFileReady_Message) m;
					
					//Descargamos el archivo
					Receiver r = new Receiver(rti_M.get_IP_Address(), rti_M.get_Port());
					r.start();
					
					//Avisamos al servidor de que ya lo hemos descargado y que puede liberar el puerto
					writer.writeObject(new ReleasePort_Message("ServerListener", "ClientListener", rti_M.get_Port()));
					break;
					
				case 404: //Not Found
					System.out.println("No se ha podido encontrar el fichero solicitado");
				}
				
				
			} catch (ClassNotFoundException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
	

}
