package ejercicio16_p;

public class Provisorio extends Estado{
	
	public void inscribir(Excursion excursion, Usuario u) {
		if(excursion.getCupoActual() < excursion.getCupoMinimo()) {
			excursion.agregarInscripto(u);
			excursion.setCupoActual(excursion.getCupoActual() + 1);
		}
		if(excursion.getCupoActual() == excursion.getCupoMinimo()) {
			excursion.setEstado(new Definitivo());
		}
	}
	
	public String cantidadFaltante(Excursion excursion) {
		return String.valueOf( excursion.getCupoMinimo() - excursion.getCupoActual() );
	}

}
