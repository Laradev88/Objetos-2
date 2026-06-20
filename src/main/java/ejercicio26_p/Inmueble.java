package ejercicio26_p;

public class Inmueble extends Bienes{
	private String direccion;
	private double superficie;
	private double costom2;
	
	public Inmueble(String direccion, double superficie, double costom2) {
	
		this.direccion = direccion;
		this.superficie = superficie;
		this.costom2 = costom2;
	}
	
	public double calcularValor() {
		return this.superficie * this.costom2;
	}
	
	public double getLiquidez() {
		return 0.2;
	}
	
	

}