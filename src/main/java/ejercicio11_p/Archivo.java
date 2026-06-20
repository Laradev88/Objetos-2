package ejercicio11_p;

import java.time.LocalDate;
import java.util.*;

public class Archivo extends ElementoFS {

	public Archivo(String nombre, LocalDate fecha, double tamaño) {
		super(nombre, fecha, tamaño);
	}
	
	public Archivo archivoMasGrande() {
	    return this;
	}
	
	public Archivo archivoMasNuevo() {
		return this;
	}
	
	public ElementoFS buscar(String nombre) {
		if(this.getNombre().equals(nombre)) {
			return this;
		}
		
		return null;
	}
	
	public List<ElementoFS> buscarTodos(String nombre) {

	    if(this.getNombre().equals(nombre)) {
	        return List.of(this);
	    }

	    return new ArrayList<>();
	}
	
	
	public String listadoDeContenido(String path) {

	    return path + "/" + this.getNombre();
	}
	
}
