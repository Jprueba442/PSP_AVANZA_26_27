package fablab;

public class GeneradorClientes implements Runnable{
	
	//ATRIBUTOS
	private Cliente cliente;
	private GestorFabLab gestor;
	
	//CONSTRUCTOR
	public GeneradorClientes(Cliente cliente, GestorFabLab gestor) {
		
		this.cliente = cliente;
		this.gestor = gestor;
		
	}//constructor
	
	public void run() {
		
		try {
			
			Thread.sleep(500);  //El generador espera 500 milisegundos
			
		}catch (InterruptedException e) {
			Thread.currentThread().interrupt();
			return;
		}
		
		System.out.println(cliente.getId() + " llega y solicita una impresión en " + cliente.getMaterial());
	
		gestor.agregarCliente(cliente);  //Añade cliente a la cola. 
	
	}//run

}//class
