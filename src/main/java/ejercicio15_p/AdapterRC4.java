package ejercicio15_p;

public class AdapterRC4 extends Encriptador{
	private RC4 rc4;
	
	public AdapterRC4() {
		this.rc4 = new RC4();
	}
	
	public String enviar(String message) {
		return this.rc4.encriptar(message, "clave");
	}
	
	public String recibir(String message) {
		return this.rc4.desencriptar(message, "clave"); // aca habria que mandarle como mensaje -> this.enviar(message)? igual en feistel?
	}

}
