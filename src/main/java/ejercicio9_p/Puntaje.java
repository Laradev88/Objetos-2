package ejercicio9_p;

import java.util.Comparator;
import java.util.List;

public class Puntaje implements Criterio{
	
	public List<Pelicula> sugerir(List<Pelicula> peliculas, List<Pelicula> reproducidas){
		return this.peliculasNoRepro(peliculas, reproducidas).stream()
				.sorted(Comparator.comparing((Pelicula p) -> p.getPuntaje()) //ordena 1..10
				.thenComparing(p -> p.getAño())
				.reversed())// invierte 10..1
				.limit(3)
				.toList();
	}
	
	public List<Pelicula> peliculasNoRepro(List<Pelicula> peliculas, List<Pelicula> reproducidas){
		return peliculas.stream()
				.filter(p -> ! reproducidas.contains(p))
				.toList();
	}


}
