package ejercicio12_p;

import java.time.LocalDate;

public class Reserva {
	private int cantDias;
	private LocalDate fecha;
	private Usuario conductor;
	private AutoEnAlquiler auto;
	
	public Reserva(int cantDias, LocalDate fecha, Usuario conductor, AutoEnAlquiler auto) {
		this.cantDias = cantDias;
		this.fecha = fecha;
		this.conductor = conductor;
		this.auto = auto;
	}
	
	public double montoAPagar() {
		return this.auto.monto(this.cantDias);
	}
	
	public double montoAReembolsar() {
		return this.auto.reembolso(fecha) * this.montoAPagar();
	}

}
