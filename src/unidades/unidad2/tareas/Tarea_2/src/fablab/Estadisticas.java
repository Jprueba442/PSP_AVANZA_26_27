package fablab;

public class Estadisticas {

	//ATRIBUTOS
	private int imp1PLA = 0;
	private int imp1PETG = 0;
	private int imp1ABS = 0;

	private int imp2PLA = 0;    //Contadores
	private int imp2PETG = 0;
	private int imp2ABS = 0;

	private int imp3PLA = 0;
	private int imp3PETG = 0;
	private int imp3ABS = 0;
	
	
	//MÉTODOS
	public synchronized void registrarTrabajo(String impresora, Material material) {
		
		if (impresora.equals("IMP-1")) {
			
			if (material == Material.PLA) {				
				imp1PLA++;				
			}
			else if (material == Material.PETG) {
				imp1PETG++;
			}
			else if(material == Material.ABS) {
				imp1ABS++;
			}
			
		}//if
		
		else if (impresora.equals("IMP-2")) {
			
			if (material == Material.PLA) {				
				imp2PLA++;				
			}
			else if (material == Material.PETG) {
				imp2PETG++;
			}
			else if(material == Material.ABS) {
				imp2ABS++;
			}
			
		}//else if 
		
		else if(impresora.equals("IMP-3")) {
			
			if (material == Material.PLA) {				
				imp3PLA++;				
			}
			else if (material == Material.PETG) {
				imp3PETG++;
			}
			else if(material == Material.ABS) {
				imp3ABS++;
			}
			
		}//else if
		
	}//registrarTrabajo
	
	
	public void mostrarEstadisticas() {
		System.out.println("\n");
		System.out.println("------------ESTADISTICAS FABLAB-----------");
		System.out.println("\n");
		System.out.println("IMPRESORA IMP-1");
		System.out.println("\n");
		System.out.println("PLA: " + imp1PLA + " trabajos");
		System.out.println("PETG: " + imp1PETG + " trabajos");
		System.out.println("ABS: " + imp1ABS + " trabajos");
		System.out.println("\n");
		
		System.out.println("IMPRESORA IMP-2");
		System.out.println("\n");
		System.out.println("PLA: " + imp2PLA + " trabajos");
		System.out.println("PETG: " + imp2PETG + " trabajos");
		System.out.println("ABS: " + imp2ABS + " trabajos");
		System.out.println("\n");
		
		System.out.println("IMPRESORA IMP-3");
		System.out.println("\n");
		System.out.println("PLA: " + imp3PLA + " trabajos");
		System.out.println("PETG: " + imp3PETG + " trabajos");
		System.out.println("ABS: " + imp3ABS + " trabajos");
		System.out.println("\n");
		
	}//mostrarEstadisticas
	
}//class
