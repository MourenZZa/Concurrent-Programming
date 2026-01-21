package Parte2;

import java.io.Serializable;

@SuppressWarnings("serial")
public abstract class Message implements Serializable{
	private String Origin;
	private String Destination;
	
	Message(String Origin, String Destination){
		this.Origin = Origin;
		this.Destination = Destination;
	}
	
	//Getters
	abstract int getType();
	
	String get_Origin() {
		return Origin;
	}
	
	String get_Destination() {
		return Destination;
	}
}
