package ejercicio9_p;

import java.util.List;

public interface Criterio {
	public List<Pelicula> sugerir(List<Pelicula> peliculas, List<Pelicula> reproducidas);

}
