package Parte2;

import java.net.InetAddress;

// El cliente lo utiliza para avisar al servidor de que el archivo que queria ser descargado por otro usuario ya ha sido enviado
// Tambien contiene los datos del dueño para que puedan comunicarse entre ellos y realizar la transmisión peer to peer
public class RequestedFileSent_Message extends Message {
	private static final long serialVersionUID = 1L;
	private InetAddress IP_Address;
	private int Port;
	
	RequestedFileSent_Message(String Origin, String Destination, InetAddress IP_Address, int Port){
		super(Origin,Destination);
		this.IP_Address = IP_Address;
		this.Port = Port;
	}
	
	InetAddress get_IP_Address() {
		return IP_Address;
	}
	
	int get_Port() {
		return Port;
	}
	
	int getType() {
		return 206;
	}
	
}
