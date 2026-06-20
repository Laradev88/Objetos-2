package ejercicio2_p;

public class Temporario extends Empleado{
	private int cantHoras;
	
	public Temporario(boolean estaCasado, int cantHijos, int cantHoras) {
		super(estaCasado, cantHijos);
		this.cantHoras = cantHoras;
	}
	
	public double basico() {
		return 20000 + (this.cantHoras * 300);
	}
	
	public double adicional() {
		double aux = 2000 * this.getCantHijos();
		
		if(this.isEstaCasado()) {
			aux += 5000;	
		}
		
		return aux;
	}
	
}
