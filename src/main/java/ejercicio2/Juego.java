package ejercicio2;

public class Juego {
	
	private int[][] tablero;
	
	public Juego() {
		
	}
	
	@SuppressWarnings("unused")
	private void inicializarTablero() {
		int [][] t = {
				{0, -1, 1}, 
		  	    {1, 0, -1}, 
			    {-1, 1, 0}
		};
		this.tablero = t;
	}
	
	// 			piedra		papel		tijera
	//piedra	0			-1			1
	//papel		1			0			-1
	//tijera	-1			1			0
	
	public int combate(Opciones op1, Opciones op2) {
		return this.tablero[op1.getIndex()][ op2.getIndex()];
	}
}
