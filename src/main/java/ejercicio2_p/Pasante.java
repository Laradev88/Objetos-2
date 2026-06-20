package ejercicio2_p;

public class Pasante extends Empleado {
private int cantExamenes;
	
	public Pasante(boolean estaCasado, int cantHijos, int cantExamenes) {
		super(estaCasado, cantHijos);
		this.cantExamenes = cantExamenes;
	}
	
	public double basico() {
		return 20000;
	}
	
	public double adicional() {
		
		return 2000 * this.cantExamenes;
	}

}
