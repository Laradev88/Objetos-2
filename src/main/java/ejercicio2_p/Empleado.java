package ejercicio2_p;

public abstract class Empleado {
	private boolean estaCasado;
	private int cantHijos;
	
	public Empleado(boolean estaCasado, int cantHijos) {
		this.estaCasado = estaCasado;
		this.cantHijos = cantHijos;
		
	}
	
	public double sueldo() {
		return this.basico() + this.adicional() - this.descuento();
	}
	
	public abstract double basico();
	public abstract double adicional();
	
	public double descuento() {
		return (this.basico() * 0.13 ) + (this.adicional() * 0.05);
	}

	
	public boolean isEstaCasado() {
		return estaCasado;
	}

	public int getCantHijos() {
		return cantHijos;
	}

	public void setEstaCasado(boolean estaCasado) {
		this.estaCasado = estaCasado;
	}

	public void setCantHijos(int cantHijos) {
		this.cantHijos = cantHijos;
	}
	
	

}
