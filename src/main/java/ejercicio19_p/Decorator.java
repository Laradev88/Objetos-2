package ejercicio19_p;

import java.time.LocalDate;

public abstract class Decorator implements InterfaceArchivo{
	protected InterfaceArchivo archivo;
	
	public Decorator(InterfaceArchivo archivo) {
		this.archivo = archivo;
	}
	
	public String getExtension() {
		return this.archivo.getExtension();
	}
	
	public LocalDate getFechaCreacion() {
		return this.archivo.getFechaCreacion();
	}

}
