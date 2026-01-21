package Parte2;

//Mensaje para indicar que no se puede encontrar el fichero solicitado
public class FileNotFound_Message extends Message {

	private static final long serialVersionUID = 1L;

	FileNotFound_Message(String Origin, String Destination){
		super(Origin, Destination);
	}
	
	int getType() {
		return 404;
	}
}
