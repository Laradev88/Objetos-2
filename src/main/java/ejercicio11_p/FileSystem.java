package ejercicio11_p;

import java.util.*;
import java.util.stream.Collectors;

public class FileSystem {
	private List<ElementoFS> elementos;
	
	public FileSystem() {
		this.elementos = new ArrayList<>();
	}

	public double tamañoTotalOcupado() {
		return this.elementos.stream().mapToDouble(e -> e.getTamaño()).sum();
	}
	
	public Archivo archivoMasGrande() {
		return this.elementos.stream()
				.map(e -> e.archivoMasGrande())
				.filter(o -> o != null) //necesario en el parcial?
				.max(Comparator.comparingDouble(a -> a.getTamaño()))
				.orElse(null); //si no hay archivos, devuelve null
	}
	
	public Archivo archivoMasNuevo() {
		return this.elementos.stream()
				.map(e -> e.archivoMasNuevo())
				.filter(o -> o != null)
				.max(Comparator.comparing(a -> a.getFecha()))
				.orElse(null);
	}
	
	public ElementoFS buscar(String nombre) {

		return this.elementos.stream()
				.map(e -> e.buscar(nombre))
				.filter(e -> e != null)
				.findFirst()
				.orElse(null);
	}
	
	public List<ElementoFS> buscarTodos(String nombre) {

	    List<ElementoFS> resultado = new ArrayList<>();

	    this.elementos.forEach(
	        e -> resultado.addAll(e.buscarTodos(nombre))
	    );

	    return resultado;
	}
	
	public String listadoDeContenido() {

	    return this.elementos.stream()
	            .map(e -> e.listadoDeContenido(""))
	            .collect(Collectors.joining("\n"));
	}
	
	/* con streams
	  
	  public List<ElementoFS> buscarTodos(String nombre) {

    return this.elementos.stream()
            .flatMap(e -> e.buscarTodos(nombre).stream())
            .toList();
	}
	 */
	
}
