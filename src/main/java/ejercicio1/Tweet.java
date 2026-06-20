package ejercicio1;

public class Tweet {
	private String texto;
	
	public Tweet(String texto) {
		this.texto = texto;
	}
	
	public Retweet retweetear() {
		return new Retweet(this);
	}
	
	protected String getTexto() {
		return this.texto;
	}

}
