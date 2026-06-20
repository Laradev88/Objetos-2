package ejercicio11_p;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class Directorio extends ElementoFS{
	private List<ElementoFS> elementos;

	public Directorio(String nombre, LocalDate fecha) {
		super(nombre, fecha, 32);
		this.elementos = new ArrayList<>();
	}
	
	public double getTamaño() {
		return this.elementos.stream().mapToDouble(e -> e.getTamaño()).sum() + 32 ;//esta bien +32?
	}
	
	
	public Archivo archivoMasGrande() {

	    return this.elementos.stream()
	            .map(e -> e.archivoMasGrande())
	            .filter(o -> o != null)
	            .max(Comparator.comparingDouble(a -> a.getTamaño()))
	            .orElse(null);
	}
	
	public Archivo archivoMasNuevo() {
		return this.elementos.stream()
				.map(e -> e.archivoMasNuevo())
				.filter(o -> o != null)
				.max(Comparator.comparing(a -> a.getFecha()))
				.orElse(null);
	}
	
	public ElementoFS buscar(String nombre) {
		
		if(this.getNombre().equals(nombre)) {
			return this;
		}
		
		return this.elementos.stream()
				.map(e -> e.buscar(nombre))
				.filter(e -> e != null)
				.findFirst()
				.orElse(null);
	}
	
	public List<ElementoFS> buscarTodos(String nombre) { //hay otra forma?

	    List<ElementoFS> resultado = new ArrayList<>();

	    if(this.getNombre().equals(nombre)) {
	        resultado.add(this);
	    }

	    this.elementos.forEach(
	        e -> resultado.addAll(e.buscarTodos(nombre))
	    );

	    return resultado;
	}
	
	@Override
	public String listadoDeContenido(String path) {

	    String rutaActual = path + "/" + this.getNombre();

	    return rutaActual + "\n" +

	            this.elementos.stream()
	                .map(e -> e.listadoDeContenido(rutaActual))
	                .collect(Collectors.joining("\n"));
	}
	
	
}