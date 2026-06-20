package ejercicio9_p;

import java.util.Comparator;
import java.util.List;

public class Novedad implements Criterio{
	
	public List<Pelicula> sugerir(List<Pelicula> peliculas, List<Pelicula> reproducidas){
		return this.peliculasNoRepro(peliculas, reproducidas).stream()
				.sorted(Comparator.comparing((Pelicula p) -> p.getAño()) //hacer metodo que ordene por año en Criterio pq puntaje tamb lo usa?
				.reversed())
				.limit(3)
				.toList();
	}
	
	public List<Pelicula> peliculasNoRepro(List<Pelicula> peliculas, List<Pelicula> reproducidas){ //subir el metodo a Criterio pq puntaje tamb lo usa?
		return peliculas.stream()
				.filter(p -> ! reproducidas.contains(p))
				.toList();
	}

}
