package ejercicio15_p;

public class AdapterFeistelCipher extends Encriptador{
	private FeistelCipher feistelCipher;
	
	public AdapterFeistelCipher() {
		this.feistelCipher = new FeistelCipher("clave");
	}
	
	public String enviar(String message) {
		return this.feistelCipher.encode(message);
	}
	
	public String recibir(String message) {
		return this.feistelCipher.encode(message);
	}

}
