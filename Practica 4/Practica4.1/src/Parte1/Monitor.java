package Parte1;

public class Monitor {
	private int v = 0;
	
	public int get_v() {
		return v;
	}
	
	public synchronized void Incrementar() {
		v++;
	}
	
	public synchronized void Decrementar() {
		v--;
	}
}
