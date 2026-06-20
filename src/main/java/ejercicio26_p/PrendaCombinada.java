package ejercicio26_p;

import java.util.LinkedList;
import java.util.List;

public class PrendaCombinada extends Bienes{
	private List<Bienes> bienes;
	
	public PrendaCombinada() {
		this.bienes = new LinkedList<>();
	}
	
	public double calcularValor() {
		return this.bienes.stream().mapToDouble(b -> b.calcularValor()).sum();
	}
	
	public double getLiquidez() {
		return 0.5;
	}
	
	public void agregar(Bienes bien) {
		this.bienes.add(bien);
	}

	public void eliminar(Bienes bien) {
		this.bienes.remove(bien);
	}

}
