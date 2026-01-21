package Parte2;

//Mnesaje que utiliza el servidor para avisar al cliente de que ha recibido su petición de inicio de sesión
public class SuccessfulLogin_Message extends Message {

	private static final long serialVersionUID = 1L;

SuccessfulLogin_Message(String Origin, String Destination){
	 super(Origin, Destination);
 }
 
 int getType() {
	 return 201;
 }
}
