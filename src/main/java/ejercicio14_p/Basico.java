package ejercicio14_p;

public class Basico extends BuilderPC{
	
	
	public void buildProcesador() {
		pc.setProcesador(new Componente(null, null, 0, 0));
	}
	
	public void buildRam() {
		pc.setRam(new Componente(null, null, 0, 0));
	}
	
	public void buildDisco() {
		pc.setDisco(new Componente(null, null, 0, 0));
	}
	
	public void buildGrafica() {
		pc.setGrafica(new Componente(null, null, 0, 0));
	}
	
	public void buildGabinete() {
		pc.setGabinete(new Componente(null, null, 0, 0));
	}

}
