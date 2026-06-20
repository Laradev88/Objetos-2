package ejercicio14_p;

public class PC {
	private Componente procesador; 
	private Componente ram;
	private Componente disco;
	private Componente grafica;
	private Componente gabinete;
	
	
	public void setProcesador(Componente procesador) {
		this.procesador = procesador;
	}
	public void setRam(Componente ram) {
		this.ram = ram;
	}
	public void setDisco(Componente disco) {
		this.disco = disco;
	}
	public void setGrafica(Componente grafica) {
		this.grafica = grafica;
	}
	public void setGabinete(Componente gabinete) {
		this.gabinete = gabinete;
	}
	
	public double calcularConsumo() {
		return this.procesador.getConsumo() + this.ram.getConsumo() + this.disco.getConsumo() + this.gabinete.getConsumo() + this.grafica.getConsumo();
	}
	
	public double calcularPrecio() {
		return this.procesador.getPrecio() + this.ram.getPrecio() + this.disco.getPrecio() + this.grafica.getPrecio() + this.gabinete.getPrecio();
	}
	
	

}
