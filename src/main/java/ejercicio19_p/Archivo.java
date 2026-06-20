package ejercicio19_p;

import java.time.LocalDate;

public class Archivo implements InterfaceArchivo{
	private String nombre;
	private String extension;
	private String tamaño;
	private LocalDate fechaCreacion;
	private LocalDate fechaModificacion;
	private String permisos;
	
	
	public Archivo(String nombre, String extension) {
		this.nombre = nombre;
		this.extension = extension;
		this.fechaCreacion = LocalDate.now();
	}


	public String getNombre() {
		return nombre;
	}


	public String getExtension() {
		return extension;
	}

	
	public LocalDate getFechaCreacion() {
		return fechaCreacion;
	}



	public String prettyPrint(){
		return this.nombre;
	}
	
	

}
