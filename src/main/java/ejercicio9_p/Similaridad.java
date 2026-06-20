package ejercicio9_p;

import java.util.Comparator;
import java.util.List;

public class Similaridad implements Criterio {
	
	public List<Pelicula> sugerir(List<Pelicula> peliculas, List<Pelicula> reproducidas){
		return peliculas.stream().filter(p -> ! reproducidas.contains(p)) //saca las peliculas ya vistas
				.filter(p -> reproducidas.stream().anyMatch(r -> p.esSimilar(r))) //compara pelicula no vista con las vistas y guarda las similares
				.sorted(Comparator.comparing((Pelicula p) -> p.getAño()) // ordena de mas a menos reciente
				.reversed())
				.limit(3)
				.toList();
			
	}

}
