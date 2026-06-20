package ejercicio14_p;

public abstract class BuilderPC {
	protected PC pc; //protected?
	
	public BuilderPC() {
		this.pc = new PC();
	}
	
	public PC getPC() {
		return this.pc;
	}
	
	 public abstract void buildProcesador();
	 public abstract void buildRam();
	 public abstract void buildDisco();
     public abstract void buildGrafica();
     public abstract void buildGabinete();
	 

}
