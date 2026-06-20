package ejercicio16_p;

public class Cerrado extends Estado{
	
	public void inscribir(Excursion excursion, Usuario u) {
		excursion.agregarEspera(u);
	}
	
	public String cantidadFaltante(Excursion excursion) {
		return "";
	}
	

}
