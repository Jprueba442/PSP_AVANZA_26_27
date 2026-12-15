package unidades.unidad1.tareas.Tarea_1.ejercicio2;

import java.io.BufferedWriter;
import java.io.BufferedReader;
import java.io.FileWriter;
import java.io.FileReader;
import java.nio.charset.StandardCharsets;


public class CoordinarProcesos {     //Clase padre

	public static void main(String[] args) throws Exception {
		
		String ficheroEntrada = args[0];
		int n = Integer.parseInt(args[1]);
		String ficheroSalidaFinal = args[2];
		
		BufferedReader lector = new BufferedReader(new FileReader(ficheroEntrada, StandardCharsets.UTF_16));
		
		String cabecera = lector.readLine(); //Cabecera
		
		int totalLecturas = 0;
		String linea;
		
		while ((linea = lector.readLine()) != null) {			
			totalLecturas++;			
		}//while
		
		lector.close();
		
		//Calcular lecturas por tramo
		
		int lecturasPorTramo = (int) Math.ceil((double) totalLecturas / n);
		
		//Crear los ficheros de las partes
		
		lector = new BufferedReader(new FileReader(ficheroEntrada, StandardCharsets.UTF_16));
		
		cabecera = lector.readLine();
		
		
		for (int i = 0; i < n; i++) {
			
			BufferedWriter escritorParte = new BufferedWriter(new FileWriter("parte" + i + ".csv", StandardCharsets.UTF_16));
						
			escritorParte.write(cabecera);
			escritorParte.newLine();
			
			int contador = 0;
			
			while (contador < lecturasPorTramo && (linea = lector.readLine()) != null) {
				
				escritorParte.write(linea);
				escritorParte.newLine();
				contador++;
				
			}//while
			
			
			escritorParte.close();
			
		}//for
		
		lector.close();
		
		Process[] procesos = new Process[n];
		
		for (int i = 0; i < n; i++) {
		
		ProcessBuilder pb;
		
		if (args.length > 3) {
			
			pb = new ProcessBuilder(
				
				"java",
				"-cp",   //classpath
				"C:\\Users\\juanlu\\Desktop\\FP DESARROLLO DE APLICACIONES\\DESARROLLO APLICACIONES MULTIPLATAFORMA\\Programación de Servicios y Procesos\\PSP_AVANZA_26_27\\bin",
				"unidades.unidad1.tareas.Tarea_1.ejercicio2.TransformarLecturas",  //clase
				"parte" + i + ".csv",
				"salida" + i + ".csv",
				args[3]
				
				);
			
		} else {

	        pb = new ProcessBuilder(
	                "java",
	                "-cp",
	                "C:\\Users\\juanlu\\Desktop\\FP DESARROLLO DE APLICACIONES\\DESARROLLO APLICACIONES MULTIPLATAFORMA\\Programación de Servicios y Procesos\\PSP_AVANZA_26_27\\bin",
	                "unidades.unidad1.tareas.Tarea_1.ejercicio2.TransformarLecturas",
	                "parte" + i + ".csv",
	                "salida" + i + ".csv"
	        );
	    }
		
		procesos[i] = pb.start();	  //Inicia los procesos hijos (TransformarLecturas).		
		
		}//for
		
		for (int i = 0; i < n; i++) {
			
			procesos[i].waitFor();   //Esperamos a que terminen
			
		}//for
			
		
		//Fusionamos resultados
		
		BufferedWriter escritor = new BufferedWriter(new FileWriter(ficheroSalidaFinal, StandardCharsets.UTF_16));
		
		boolean cabeceraEscrita = false;
		
		for (int i = 0; i < n; i++) {
			
			BufferedReader lectorSalida = new BufferedReader(new FileReader("salida" + i + ".csv", StandardCharsets.UTF_16));
			
			String lineaSalida = lectorSalida.readLine();
			
			if (!cabeceraEscrita && lineaSalida !=null ) {
				
				escritor.write(lineaSalida);
				escritor.newLine();
				cabeceraEscrita = true;
			
			}//if
			
			while ((lineaSalida = lectorSalida.readLine()) != null) {
				
				escritor.write(lineaSalida);
				escritor.newLine();
				
			}//while
			
			lectorSalida.close();
			
		}
			
			escritor.close();					
	
	
		
	}//main	
	
}//class
