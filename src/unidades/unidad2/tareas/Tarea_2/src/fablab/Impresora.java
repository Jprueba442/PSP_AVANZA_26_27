package fablab;

public class Impresora implements Runnable {

	//ATRIBUTOS
	private String id_impresora;
	private GestorFabLab gestor;
	private Estadisticas estadistica;
	
	//CONSTRUCTOR 
	public Impresora(String id_impresora, GestorFabLab gestor, Estadisticas estadistica) {
		this.id_impresora = id_impresora;
		this.gestor = gestor;
		this.estadistica = estadistica;
	}
	
	//MÉTODOS
	@Override
	public void run() {
		
		while (true) {
			
			Cliente cliente = gestor.sacarCliente();
			
			if ( cliente == null) { //Si al sacar cliente es null termina
				return;
			}
			
			if (cliente.esFin()) {   //Comprueba que no es una señal FIN
				return;  //si es True significa que se ha alcanzado el final de la cola
			}//if
			else {
				boolean impresionCorrecta = true;
				
				int tiempo = cliente.getMaterial().getTiempoImpresion();			
								
					boolean permisoAdquirido = gestor.adquirirPermiso();
					
					if (!permisoAdquirido) {	//Si no obtiene el permiso termina el hilo				
						return;
					}
					
					System.out.println(id_impresora + " comienza a imprimir para " + cliente.getId()+ "("+cliente.getMaterial()+")");
					
				try {
					
					Thread.sleep(tiempo);
					
				}catch (InterruptedException e){
					impresionCorrecta = false;
					Thread.currentThread().interrupt();
				}
				
				finally {
					gestor.liberarPermiso();
				}
				
				if(impresionCorrecta) {
					System.out.println(id_impresora + " termina la impresión de " + cliente.getId());
					estadistica.registrarTrabajo(id_impresora, cliente.getMaterial());
				}else {
					return;
				}
			}
		}//while	
		
		
		
	}//run
	
			
}//Impresora
