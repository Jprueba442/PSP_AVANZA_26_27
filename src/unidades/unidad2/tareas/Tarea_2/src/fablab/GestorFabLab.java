package fablab;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.Semaphore;

public class GestorFabLab {
	
	private BlockingQueue<Cliente> colaClientes; //Creamos la cola de clientes
	private Semaphore semaforo;   //Declaramos el semáforo
	
	//CONSTRUCTOR
	public GestorFabLab(){
		colaClientes = new LinkedBlockingQueue<>();  //Inicializamos la cola
		semaforo = new Semaphore(3);  //Inicializamos el semáforo con 3 permisos (uno por impresora)
	}
	
	//MÉTODOS
	public void agregarCliente(Cliente cliente) {
		if (cliente != null) {
			try {
				colaClientes.put(cliente);
			}catch (InterruptedException e) {
				Thread.currentThread().interrupt();
			}
		}//if
	}//agregarCliente
	
	public Cliente sacarCliente() {
		
		Cliente cliente;
		
		try {
			
		 cliente = colaClientes.take();  //Extrae el primer cliente disponible de la cola (FIFO) y lo guardamos en la variable 'cliente'
		 return cliente;
		 
		}catch (InterruptedException e){
			Thread.currentThread().interrupt();
			return null;  //En caso de que se produzca una excepción
		}		
					
	}//sacarCliente
	
	public boolean adquirirPermiso() {
		
		boolean permisoAdquirido = false;
		
		try {
			
			semaforo.acquire();               //Adquiere permiso con acquire()
			permisoAdquirido = true;
			
		}catch (InterruptedException e) {
			Thread.currentThread().interrupt();	
			System.out.println("No se ha conseguido ningún permiso");			
		}
		
		return permisoAdquirido;		
		
	}//adquirirPermiso
	
	
	public void liberarPermiso() {		
			semaforo.release();		 //Libera un permiso
	}//liberarPermiso
	
	
	public void finalizarFabLab() {   //Introduce tres señales de finalización en la cola
		
		try {
			
			colaClientes.put(new Cliente("FIN-1"));
			colaClientes.put(new Cliente("FIN-2"));
			colaClientes.put(new Cliente("FIN-3"));
			
		}catch (InterruptedException e){
			Thread.currentThread().interrupt();
		}
		
	}//finalizarFabLab

}//class
