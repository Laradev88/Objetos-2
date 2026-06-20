package ejercicio19_p;

public class D_Fecha_Creacion extends Decorator{
	
	public D_Fecha_Creacion(InterfaceArchivo archivo) {
		super(archivo);
	}
	
	public String prettyPrint() {
		return this.archivo.prettyPrint() + " - " +  this.archivo.getFechaCreacion();
	}
	

}
