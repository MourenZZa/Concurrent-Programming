package Parte2;

//Mensaje utilizado para avisar al servidor de que el archivo que fue solicitado ya ha sido descargado
//mediante la comunicación peer to peer y que en consecuencia se puede liberar el puerto que habia
//sido asignado para la comunicación
public class ReleasePort_Message extends Message {
	
	private static final long serialVersionUID = 1L;
	private int Port;
	
	ReleasePort_Message(String Origin, String Destination, int Port){
		super(Origin, Destination);
		this.Port = Port;
	}
	
	int get_Port() {
		return Port;
	}
	
	int getType() {
		return 210;
	}
	
}
