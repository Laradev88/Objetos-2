package ejercicio26_p;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Alquiler extends Bienes{
	private LocalDate fechainicio;
	private LocalDate fechafin;
	private double costoMensual;
	
	public Alquiler(LocalDate fechainicio, LocalDate fechafin, double costoMensual) {
		
		this.fechainicio = fechainicio;
		this.fechafin = fechafin;
		this.costoMensual = costoMensual;
	}
	
	public double calcularValor() {
		return ChronoUnit.MONTHS.between(this.fechainicio, this.fechafin) * this.costoMensual;
	}
	
	public double getLiquidez() {
		return 0.9;
	}
	
	
	

}
