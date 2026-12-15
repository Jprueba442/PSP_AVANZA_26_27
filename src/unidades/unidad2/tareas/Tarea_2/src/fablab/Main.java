package fablab;

import java.util.Random;
import java.util.ArrayList;


public class Main {
	
	public static void main(String[] args) {
		
		//Creamos el gestor
		GestorFabLab gestor = new GestorFabLab();
		
		//Creamos objeto estadistica
		Estadisticas estadistica = new Estadisticas();
		
		//Creamos impresoras
		Impresora impresora1 = new Impresora("IMP-1", gestor, estadistica);
		Impresora impresora2 = new Impresora("IMP-2", gestor, estadistica);
		Impresora impresora3 = new Impresora("IMP-3", gestor, estadistica);
		
		//Creamos los hilos
		Thread hilo1 = new Thread(impresora1);
		Thread hilo2 = new Thread(impresora2);
		Thread hilo3 = new Thread(impresora3);
		
		//Arrancamos los hilos 
		hilo1.start();             //Trabajan en Concurrencia
		hilo2.start();
		hilo3.start();
		
		//Creamos clientes
		
		int numeroClientes = 10;
		
		Random aleatorio = new Random();
		
		Material[] materiales = {    //Array de materiales				
				Material.PLA,
				Material.PETG,
				Material.ABS				
		};//materiales
		
			
		ArrayList<Thread> listaHilos = new ArrayList<>();
		
		for(int i=0; i < numeroClientes; i++) {
			
			Cliente cliente = new Cliente("CLI-" + (i+1), materiales[aleatorio.nextInt(3)]);
			
			GeneradorClientes generador = new GeneradorClientes(cliente, gestor);
			
			Thread hiloGenerador = new Thread(generador);
			
			listaHilos.add(hiloGenerador);
			
			hiloGenerador.start();
			
		}//for
		 
		
		boolean interrumpido = false;  //Inicialmente no hemos recibido ninguna interrupción
			
					
			for (int i = 0; i < listaHilos.size(); i++) {
				
				boolean terminado = false;
				
				while (!terminado) {
					
					try {
				
						listaHilos.get(i).join();
						terminado = true;
			
					}catch (InterruptedException e){
						interrumpido = true;
					}
				}//while
			}//for
					
		gestor.finalizarFabLab(); //Introducimos señales de FIN
		
		try {
			
			hilo1.join();
			hilo2.join();   //Esperamos a que terminen las impresoras
			hilo3.join();
			
		}catch (InterruptedException e){
			Thread.currentThread().interrupt();
		}
		
		System.out.println("FABLAB: Todos los trabajos han finalizado");
		estadistica.mostrarEstadisticas();
		
	}//main
}//Class
