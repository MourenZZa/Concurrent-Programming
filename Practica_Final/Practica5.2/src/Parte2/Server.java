// Santiago Mourenza Rivero

package Parte2;

import java.io.BufferedReader;
import java.io.FileReader;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.Semaphore;

// Adaptado al problema readers/writers usando sem�foros
public class Server {
	//Inicializamos los monitores
	protected static UsersMonitor uM = new UsersMonitor();
	protected static PortCheckerMonitor pM = new PortCheckerMonitor();
	
	//Mapa de ficheros con los usuarios que lo comparten 
	protected static Map<String, Set<String>> userFilesMap = new TreeMap<>();
	
	
	// N�mero de lectores activos
	private static int nr = 0;
	// Sem�foro para el acceso al mapa de usuarios 
	protected static Semaphore semUserFilesMap = new Semaphore(1);
	// Sem�foro para el acceso del lector a la variable nr
	protected static Semaphore mutexR = new Semaphore(1);
	
	
	@SuppressWarnings("resource")
	public static void main(String[] args) throws Exception {
		if(args.length < 1) {
			System.out.println("Error: Es necesario un puerto para establecer la comunicaci�n");
			System.exit(-1);
		}
		
		//args[0] contiene el puerto para la conexi�n
		int Port = Integer.parseInt(args[0]);
		
		//Cargamos la informaci�n de los usuarios registrados en el sistema
		BufferedReader reader = new BufferedReader(new FileReader("database.txt"));
		String username;
		
		while((username = reader.readLine()) != null) {
			for(String filename : reader.readLine().split(" ")) 
				update_UsersFileMap(filename, username);
		}
		
		//Canal de comunicaci�n Cliente/Servidor
		ServerSocket serverSck = new ServerSocket(Port);
		
				
		while(true) {
			//El servidor acepta la petici�n del cliente y obtiene
			//un nuevo socket vinculado al mismo puerto local
			Socket sck = serverSck.accept();
				
			//Abre un nuevo hilo y lo ejecuta para atender las peticiones del cliente
			ClientListener l = new ClientListener(sck);
			l.start();
		}
	}
	
	//Actualiza el mapa de archivos compartidos
	protected static void update_UsersFileMap(String Filename, String Username) throws InterruptedException {
		semUserFilesMap.acquire();
		
		if(!userFilesMap.containsKey(Filename)) {
			Set<String> set = new HashSet<String>();
			set.add(Username);
			userFilesMap.put(Filename, set);
		} else userFilesMap.get(Filename).add(Username);
		
		semUserFilesMap.release();
	}
	
	//Comprueba si el archivo esta siendo compartido en la red
	protected static boolean isShared(String Filename) throws InterruptedException {
		mutexR.acquire();
		nr++;
		if(nr == 1) 
			semUserFilesMap.acquire();
		mutexR.release();
		
		boolean registered = userFilesMap.containsKey(Filename);
		
		mutexR.acquire();
		nr--;
		if(nr == 0)
			semUserFilesMap.release();
		mutexR.release();
		
		return registered;
	}
	
	//Comprueba si un usuario es due�o de un archivo
	protected static boolean isOwnedBy(String Username, String Filename) throws InterruptedException {
		mutexR.acquire();
		nr++;
		if(nr == 1) 
			semUserFilesMap.acquire();
		mutexR.release();
		
		boolean owned = userFilesMap.get(Filename).contains(Username); 

		mutexR.acquire();
		nr--;
		if(nr == 0)
			semUserFilesMap.release();
		mutexR.release();
		
		return owned;
	}
	
	//Devuelve una lista con todos los archivos compartidos
	protected static List<String> getFilenames() throws InterruptedException {
		mutexR.acquire();
		nr++;
		if(nr == 1) 
			semUserFilesMap.acquire();
		mutexR.release();
		
		List<String> list = new ArrayList<>();
		for(String filename : userFilesMap.keySet()) 
			list.add(filename);
		
		mutexR.acquire();
		nr--;
		if(nr == 0)
			semUserFilesMap.release();
		mutexR.release();
		
		return list;
	} 
	
	//Devuelve una lista con los due�os de un archivo
	protected static List<String> getOwners(String Filename) throws InterruptedException{
		mutexR.acquire();
		nr++;
		if(nr == 1) 
			semUserFilesMap.acquire();
		mutexR.release();
		
		List<String> list = new ArrayList<>();
		list.addAll(userFilesMap.get(Filename));
		
		mutexR.acquire();
		nr--;
		if(nr == 0)
			semUserFilesMap.release();
		mutexR.release();
		
		return list;
	}
}
