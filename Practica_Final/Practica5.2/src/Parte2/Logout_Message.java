package Parte2;

//Mensaje utilizado para que tanto cliente y servidor se avisen mutuamente de los intentos de cerrar sesión 
// y de su correcta realización
public class Logout_Message extends Message {

	private static final long serialVersionUID = 1L;

	Logout_Message(String Origin, String Destination){
		super(Origin, Destination);
	}

	int getType() {
		return 0;
	}
}
