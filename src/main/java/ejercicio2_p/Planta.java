package ejercicio2_p;

public class Planta extends Empleado{
	private int antiguedad;
	
	public Planta(boolean estaCasado, int cantHijos, int antiguedad) {
		super(estaCasado, cantHijos);
		this.antiguedad = antiguedad;
	}
	
	public double basico() {
		return 50000;
	}
	
	public double adicional() {
		double aux = (2000 * this.getCantHijos()) + 2000 * this.antiguedad;
		
		if(this.isEstaCasado()) {
			aux += 5000;	
		}
		
		return aux;
	}

}
