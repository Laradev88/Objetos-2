package ejercicio2;

public enum Opciones {
	PIEDRA(0),
	PAPEL(1),
	TIJERA(2);

	private int index;
	
	private Opciones(int index) {
		this.index = index;
	}
	
	public int getIndex() {
		return this.index;
	}
}
