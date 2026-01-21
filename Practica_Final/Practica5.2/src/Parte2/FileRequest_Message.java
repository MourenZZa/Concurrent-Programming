package Parte2;

//Mensaje para preguntar al servidor si el fichero que se ha solicitado descargar está disponible
public class FileRequest_Message extends Message {
	
	private static final long serialVersionUID = 1L;
	private String Filename;
	
	FileRequest_Message(String Origin, String Destination, String Filename){
		super(Origin,Destination);
		this.Filename = Filename;
	}
	
	String get_Filename() {
		return Filename;
	}
	
	int getType(){
		return 202;
	}
}
