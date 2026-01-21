package Parte2;

import java.util.List;
import java.util.Map;

//Mensaje que utiliza el servidor para entregar al cliente la lista de usuarios registrados 
//con sus ficheros compartidos
public class SucessfulUsersRequest_Message extends Message {
	
	private static final long serialVersionUID = 1L;
	private Map<String, List<String>> userFiles;
	
	SucessfulUsersRequest_Message(String Origin, String Destination, Map<String, List<String>> userFiles){
		super(Origin,Destination);
		this.userFiles = userFiles;
	}
	
	Map<String, List<String>> get_UserFiles(){
		return userFiles;
	}
	
	int getType() {
		return 205;
	}
}
