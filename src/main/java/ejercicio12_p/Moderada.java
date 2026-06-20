package ejercicio12_p;

import java.time.LocalDate;

public class Moderada  extends PoliticaCancelacion{
	
	public double porcentaje(LocalDate fecha) {
		
		if(fecha.isBefore(LocalDate.now().minusDays(7))) {
			return 0.8;
		} else if (fecha.isBefore(LocalDate.now().minusDays(2))) {
			return 0.5;
		}
		return 0; //que pasa si se hace 1 o 2 dias antes?
	}
}
