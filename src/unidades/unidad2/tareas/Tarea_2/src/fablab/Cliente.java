package fablab;

public class Cliente {
	
	//ATRIBUTOS	
	private String id;
	private Material material;
	private boolean esFin;    //true es una señal de finalización, false es un cliente normal
	
	//CONSTRUCTOR
	public Cliente(String id, Material material){
		this.id = id;
		this.material = material;
	}
	
	public Cliente(String id) {    //Segundo constructor que inicializa esFin a true
		this.id= id;
		esFin = true;
	}
	
	//MÉTODOS
	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public Material getMaterial() {
		return material;
	}

	public void setMaterial(Material material) {
		this.material = material;
	}
	
	public boolean esFin() {  //Permite consultar si esFin es true o false
		return esFin;
	}
	

}//Cliente
