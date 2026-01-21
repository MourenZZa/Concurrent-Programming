package Parte2;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

//Clase para escuchar los mensajes que el cliente manda al servidor
public class ClientListener extends Thread{
	//Canal de comunicación cliente
	private Socket sck;
	private String Username;
		
	public ClientListener(Socket sck) {
		super();
		this.sck = sck;
	}
	
	public void run() {
		try {
			//Flujos de lectura/escritura
			ObjectOutputStream writer = new ObjectOutputStream(sck.getOutputStream());
			ObjectInputStream reader = new ObjectInputStream(sck.getInputStream());
			
			boolean exit = false;
			while(!exit) {
				//Comprobamos constantemente si el cliente ha mandado una petición
				Message m = (Message) reader.readObject();
				
				switch(m.getType()) {
				case 0: //Log out
					Logout_Message lgo_M = (Logout_Message) m;
					
					//Eliminamos el usuario de la lista de usuarios en linea
					Server.uM.removeUser(m.get_Origin());
					//Avisamos al cliente de que hemos recibido su petición de cerrar sesión
					writer.writeObject(new Logout_Message("ClientListener", lgo_M.get_Origin()));
					
					//Cerramos los flujos de lectura/escritura para evitar excepciones y terminamos la ejecución
					reader.close();
					writer.close();
					exit = true;
					break;
				
				case 200: //Login
					Login_Message lgi_M = (Login_Message) m;
					Username = lgi_M.get_Origin();
					
					//Añadimos el usuario a la lista de usuarios conectados
					Server.uM.addUser(Username,writer);
					
					//Añadimos a la lista de ficheros compartidos los ficheros introducidos 
					for(String filename : lgi_M.get_OwnedFiles()) 
						Server.update_UsersFileMap(filename, Username);
					
					//Avisamos al cliente de que hemos recibido su petición de iniciar sesión
					writer.writeObject(new SuccessfulLogin_Message("ClientListener", Username));
					break;
					
				case 202: //File Request
					FileRequest_Message fr_M = (FileRequest_Message) m;
					
					//Comprobamos si el archivo solicitado esta compartido y pertenece a un usuario en linea
					if(Server.isShared(fr_M.get_Filename())) {
						String owner = null;
						for(String own : Server.getOwners(fr_M.get_Filename())) {
							if(Server.uM.isConected(own)) {
								owner = own;
								break;
							}
						}
						//Si tiene dueño solicitamos un nuevo puerto para la transmisión y avisamos al propietario con los datos 
						//necesarios para que se encargue del envío
						if(owner != null) { 
							int Port = Server.pM.acquirePort(Username);
							Server.uM.outflow(owner).writeObject(new SendFile_Message(Username, owner, fr_M.get_Filename(), Port));
						} 
						//En caso contrario avisamos al cliente de que no hemos encontrado el archivo
						else {
							writer.writeObject(new FileNotFound_Message("ClientListener", Username));
						}
					}
					else writer.writeObject(new FileNotFound_Message("ClientListener", Username));
					break;
					
				case 204: //Users Request
				    Map<String, List<String>> userFiles = new TreeMap<>();
				    
				    //Inicializamos un mapa de usuarios con los archivos compartidos
				    for(String user : Server.uM.usersList()) {
				    	userFiles.put(user, new ArrayList<>());
				    	for(String f : Server.getFilenames()) {
				    		if(Server.isOwnedBy(user, f)) {
				    			userFiles.get(user).add(f);
				    		}
				    	}
				    }
				    
				    //Avisamos al cliente con un mensaje que contiene el mapa
				    writer.writeObject(new SucessfulUsersRequest_Message("ClientListener", Username, userFiles));
				    break;
				    
				case 206: //File already sent
					
					//El fichero que el cliente que quiere descargar ya ha sido enviado por su dueño
					RequestedFileSent_Message rte_M = (RequestedFileSent_Message) m;
					
					//Comunicamos al cliente que esta intentando descargar un archivo los datos del dueño para que puedan comunicarse entre ellos 
					//y avisamos de que ya se encuentra disponible
					ObjectOutputStream w = Server.uM.outflow(rte_M.get_Destination());
					w.writeObject(new RequestedFileReady_Message("ClientListener", rte_M.get_Destination(), rte_M.get_IP_Address(), rte_M.get_Port()));
					break;
					
				case 210: //ReleasePort
					ReleasePort_Message rp_M = (ReleasePort_Message) m;
					
					//La descarga ha finalizado y podemos dejar libre el puerto que fue asignado para la comunicacion
					//peer to peer
					Server.pM.releasePort(rp_M.get_Port());
				}
			}
		} catch (IOException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
