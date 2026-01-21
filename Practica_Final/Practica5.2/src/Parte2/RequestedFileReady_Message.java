package Parte2;

import java.net.InetAddress;

//El servidor lo utiliza para avisar al cliente de que ya puede descargar el archivo que habia solicitado 
public class RequestedFileReady_Message extends Message {

	private static final long serialVersionUID = 1L;
	private int Port;
	private InetAddress IP_Address;
	
	RequestedFileReady_Message(String Origin, String Destination, InetAddress IP_Address, int Port) {
		super(Origin,Destination);
		this.IP_Address = IP_Address;
		this.Port = Port;
	}
	
	int get_Port() {
		return Port;
	}
	
	InetAddress get_IP_Address() {
		return IP_Address;
	}
	
	int getType() {
		return 207;
	}
}
