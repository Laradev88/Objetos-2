package ejercicio9_p;

import java.util.*;

public class Decodificador {
	private List<Pelicula> peliculas;
	private List<Pelicula> reproducidas;
	private Criterio criterio;
	
	public Decodificador (List<Pelicula> peliculas, Criterio criterio) {
		this.peliculas = peliculas;
		this.criterio = criterio;
	}
	
	public void setCriterio(Criterio criterio) {
		this.criterio = criterio;
	}
	
	public List<Pelicula> sugerirPelicula(){
		return this.criterio.sugerir(this.peliculas, this.reproducidas);
	}

	
	
	
}
