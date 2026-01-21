package Parte2;

//El servidor lo utiliza para avisar al dueño de que alguien ha solicitado descargar su archivo 
//y que debe enviarlo mediante la comunicación peer to peer
public class SendFile_Message extends Message{
	
	private static final long serialVersionUID = 1L;
	private String Filename;
	private int Port;
	
	SendFile_Message(String Origin, String Destination, String Filename, int Port){
		super(Origin, Destination);
		this.Filename = Filename;
		this.Port = Port;
	}
	
	String get_Filename(){
		return Filename;
	}
	
	int get_Port() {
		return Port;
	}
	
	int getType() {
		return 203;
	}

}
