package Parte2;

import java.util.List;

//Mensaje del cliente al servidor para solicitar iniciar sesión
public class Login_Message extends Message {
	
	private static final long serialVersionUID = 1L;
	//Ficheros que posee el cliente
	private List<String> OwnedFiles;
	
	Login_Message(String Origin, String Destination, List<String> OwnedFiles){
		super(Origin,Destination);
		this.OwnedFiles = OwnedFiles;
	}
	
	int getType() {
		return 200;
	}
	
	List<String> get_OwnedFiles(){
		return OwnedFiles;
	}
}
