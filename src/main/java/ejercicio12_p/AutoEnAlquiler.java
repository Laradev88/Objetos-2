package ejercicio12_p;

import java.time.LocalDate;

public class AutoEnAlquiler {
	private double precioPorDia;
	private int cantPlazas;
	private String marca;
	private PoliticaCancelacion politica;
	
	public AutoEnAlquiler(double precioPorDia, int cantPlazas, String marca, PoliticaCancelacion politica) {

		this.precioPorDia = precioPorDia;
		this.cantPlazas = cantPlazas;
		this.marca = marca;
		this.politica = politica;
	}
	
	public void setPolitica(PoliticaCancelacion politica) {
		this.politica = politica;
	}
	
	public double monto(int dias) {
		return this.precioPorDia * dias;
	}
	
	public double reembolso(LocalDate fecha) {
		return this.politica.porcentaje(fecha);
	}
	
	

}
