package ejercicio15_p;

public class Main {

	public static void main(String[] args) {
		AdapterFeistelCipher feistelCipher = new AdapterFeistelCipher();
		Mensajero mensajero = new Mensajero(feistelCipher);
		
		mensajero.enviar("hola");
		
		AdapterRC4 rc4 = new AdapterRC4();
		mensajero.setEncriptador(rc4);
		
		mensajero.enviar("hola");

	}

}
