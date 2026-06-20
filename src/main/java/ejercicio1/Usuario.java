package ejercicio1;

import java.util.*;

public class Usuario {
	private String screenName;
	private List<Tweet> tweets;
	
	public Usuario(String name) {
		this.screenName = name;
		this.tweets = new LinkedList<>();
	}
	
	public String postear(String texto) {
		if(esValido(texto)) {
			this.tweets.add(new Tweet(texto));
			return "Tweet posteado";
		}
		return "Cantidad de caracteres invalida (entre 1 y 280)";
	}
	
	private boolean esValido(String texto) {
		return texto.length() >= 1 && texto.length() <= 280;
	}
	
	public void eliminarUsuario() {
		this.eliminarTodosLosTweets(); 
	}
	
	private void eliminarTodosLosTweets() { //mejor asi o hacerlo directo en eliminarUsuario?
		this.tweets.clear();
	}
	
	public String getscreenName() { //es correcto este get?
		return this.screenName;
	}
	
	public void retweetear(Tweet t) { //nose si estara bien esta solucion
		this.tweets.add(t.retweetear());
	}

}
