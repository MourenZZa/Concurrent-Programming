package Parte2;

//Mensaje que utiliza el cliente para pedir al servidor la lista de usuarios activos
//y sus ficheros compartidos
public class UsersRequest_Message extends Message {
	
	private static final long serialVersionUID = 1L;

	UsersRequest_Message(String Origin, String Destination){
		super(Origin,Destination);
	}
	
	int getType() {
		return 204;
	}
}
