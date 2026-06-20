package ejercicio1;

import java.util.*;

public class Twitter {
	private List<Usuario> usuarios;
	
	public Twitter() {
		this.usuarios = new LinkedList<>();
	}
	
	public String eliminarUsuario(Usuario user) {
		user.eliminarUsuario();
		this.usuarios.remove(user);
		return "Usuario eliminado.";
	}

	public String agregarUsuario(Usuario user) {
		if(this.usuarios.stream().anyMatch(u -> u.getscreenName().equals(user.getscreenName()))) {
			return "No se pudo agregar usuario porque ya existe uno con el mismo screenName";
		}
		this.usuarios.add(user);
		return "Usuario agregado";
	}
}
