package fablab;

public enum Material {

	PLA(1800), 
	PETG(2200), 
	ABS(2600);
	
	private int tiempoImpresion;   //Almacena el tiempo de impresión de cada material
	
	//CONSTRUCTOR
	Material(int tiempoImpresion){
		this.tiempoImpresion = tiempoImpresion;
	}
	
	//MÉTODOS
	public int getTiempoImpresion() {
		return tiempoImpresion;
	}

	public void setTiempoImpresion(int tiempoImpresion) {
		this.tiempoImpresion = tiempoImpresion;
	}
	
	
		
}//Material
