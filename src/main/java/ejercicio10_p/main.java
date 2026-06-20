package ejercicio10_p;

public class main {

	public static void main(String[] args) {
		
		Calculadora calc = new Calculadora(); 
		calc.setValor(5); // Establece el valor inicial 
		calc.mas(); // Prepara para sumar 
		calc.setValor(3); // Suma 3 al valor acumulado 
		System.out.println(calc.resultado()); // Imprimirá "8.0"
		
		calc.mas(); // Prepara para sumar 
		calc.setValor(3); // Suma 3 al valor acumulado 
		System.out.println(calc.resultado()); // Imprimirá "11.0"
		
		calc.borrar();
		calc.setValor(2);  
		calc.mas(); 
		calc.setValor(4);  
		System.out.println(calc.resultado()); // Imprimirá "6.0"
		
		calc.mas(); 
		calc.mas(); 
		System.out.println(calc.resultado()); // Imprimirá "error"


	}

}
