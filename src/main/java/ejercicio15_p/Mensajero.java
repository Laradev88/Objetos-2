package ejercicio15_p;

public class Mensajero {
	private Encriptador encriptador;
	
	public Mensajero(Encriptador e) {
		this.encriptador = e;
	}
	
	public void setEncriptador(Encriptador e) {
		this.encriptador = e;
	}
	
	public void enviar(String mensaje) {
		this.encriptador.enviar(mensaje);
	}
	
	public void recibir(String mensaje) {
		this.encriptador.recibir(mensaje);
	}

}
