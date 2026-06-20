package ejercicio12_p;

import java.time.LocalDate;

public class Flexible extends PoliticaCancelacion{
	
	public double porcentaje(LocalDate fecha) {
		
		if(fecha.isBefore(LocalDate.now())) { //deberia chequear antes de llamar a este metodo si la fecha es anterior a hoy?
			return 1; 
		}
		
	return 0;
	}

}
