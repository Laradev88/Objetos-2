package ejercicio2;

public class Main {

	public static void main(String[] args) {
		Opciones op1 = Opciones.PAPEL;
		Opciones op2 = Opciones.PIEDRA;	
		
		Juego juego = new Juego();
		
		int ganador = juego.combate(op1, op2);
		
		switch(ganador) {
			case 0: 
				System.out.println("Empate"); 
				break;
			case 1: 
				System.out.println("op1 Gana"); 
				break;
			case 2: 
				System.out.println("op2 Gana"); 
				break;
		}
	}

}
