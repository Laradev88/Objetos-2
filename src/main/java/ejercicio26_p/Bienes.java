package ejercicio26_p;

public abstract class Bienes {
	
	public abstract	 double calcularValor();
	public abstract double getLiquidez();
	
	public double calcularValorPrendario() {
		return this.calcularValor() * this.getLiquidez();
	}

}
