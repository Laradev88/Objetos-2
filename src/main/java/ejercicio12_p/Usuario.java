package ejercicio12_p;

import java.util.*;

public class Usuario {
	private String nombre;
	private List<AutoEnAlquiler> autos;
	
	public Usuario(String nombre) {
		this.nombre = nombre;
		this.autos = new ArrayList<>();
	}

}
