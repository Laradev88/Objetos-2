package ejercicio26_p;

public class Auto extends Bienes{
	private String modelo;
	private double kilometraje;
	private double costo;
	private double antiguedad;
	
	public Auto(String modelo, double kilometraje, double costo) {
	
		this.modelo = modelo;
		this.kilometraje = kilometraje;
		this.costo = costo;
	}
	
	public double calcularValor() {
		return this.costo * (this.antiguedad * 0.10); //chequear
	}
	
	public double getLiquidez() {
		return 0.7;
	}
	
	

}
