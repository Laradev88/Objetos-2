package ejercicio11_p;

import java.time.LocalDate;
import java.util.List;

public abstract class ElementoFS {
	private String nombre;
	private LocalDate fecha;
	private double tamaño;
	
	public ElementoFS(String nombre, LocalDate fecha, double tamaño) {
		this.nombre = nombre;
		this.fecha = fecha;
		this.tamaño = tamaño;
	}
	
	public double getTamaño() { //estan bien estos get?
		return this.tamaño;
	}
	
	public LocalDate getFecha() {
		return this.fecha;
	}
	
	public String getNombre() {
		return this.nombre;
	}
	
	public abstract Archivo archivoMasGrande();
	public abstract Archivo archivoMasNuevo();
	public abstract ElementoFS buscar(String nombre);
	public abstract List<ElementoFS> buscarTodos(String nombre);
	public abstract String listadoDeContenido(String path);

}
