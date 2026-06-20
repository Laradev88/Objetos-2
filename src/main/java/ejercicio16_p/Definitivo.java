package ejercicio16_p;

public class Definitivo extends Estado{
	
	public void inscribir(Excursion excursion, Usuario u) {
		if(excursion.getCupoActual() >= excursion.getCupoMinimo() && excursion.getCupoActual() < excursion.getCupoMaximo()) {
			excursion.agregarInscripto(u);
			excursion.setCupoActual(excursion.getCupoActual() + 1);
		}
		if(excursion.getCupoActual() == excursion.getCupoMaximo()) {
			excursion.setEstado(new Cerrado());
		}
	}
	
	public String cantidadFaltante(Excursion excursion) {
		return excursion.emailsInscriptos()+ "\n" + String.valueOf( excursion.getCupoMaximo() - excursion.getCupoActual());
	}

}
