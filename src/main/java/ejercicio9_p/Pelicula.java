package ejercicio9_p;

import java.util.*;

public class Pelicula {
	private String titulo;
	private int añoEstreno;
	private double puntaje;
	private List<Pelicula> similares;
	
	public Pelicula (String titulo, int añoEstreno, double puntaje) {
		this.titulo = titulo;
		this.añoEstreno = añoEstreno;
		this.puntaje = puntaje;
		this.similares = new ArrayList<>();
	}
	
	public int getAño() {
		return this.añoEstreno;
	}
	
	public double getPuntaje() {
		return this.puntaje;
	}
	
	@Override
	public boolean equals(Object obj) { //necesario en el parcial?

	    Pelicula otra = (Pelicula) obj;

	    return this.titulo.equals(otra.titulo);
	}
	
	public void agregarSimilar(Pelicula pelicula) {
		if(! this.similares.contains(pelicula)) {
			this.similares.add(pelicula);
		}
		pelicula.agregarSimilar(this);
	}
	
	public boolean esSimilar(Pelicula p) {
		return this.similares.contains(p);
	}
}
