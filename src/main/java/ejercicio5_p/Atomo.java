package ejercicio5_p;

public class Atomo implements ElementoQuimico{
	private String nombre;
	private String simbolo;
	private int pesoMolecular;
	private int carga;
	private boolean clasificacion; //true= metal, false= no metal
	
	public Atomo(String nombre, String simbolo, int pesoMolecular, int carga, boolean clasificacion) {
		this.nombre = nombre;
		this.simbolo = simbolo;
		this.pesoMolecular = pesoMolecular;
		this.carga = carga;
		this.clasificacion = clasificacion;
	}
	
	public String formula() {
		return this.simbolo;
	}
	
	public int pesoMolecular() {
		return this.pesoMolecular;
	}
	
	public int carga() {
		return this.carga;
	}
	
	public boolean esValida() {
		return true;
	}

}
