package ejercicio19_p;

public class D_Extension extends Decorator{
	
	public D_Extension(InterfaceArchivo archivo) {
		super(archivo);
	}
	
	public String prettyPrint() {
		return this.archivo.prettyPrint() + " - " + this.archivo.getExtension();
	}
	
	
}
