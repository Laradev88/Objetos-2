package ejercicio5_p;

import java.util.*;
import java.util.stream.Collectors;

public class Union implements ElementoQuimico{
	private List<ElementoQuimico> elementos;
	
	 public Union() {
	        this.elementos = new ArrayList<>();
	    }

	    public void agregar(
	            ElementoQuimico e) {

	        elementos.add(e);
	    }

	    @Override
	    public String formula() { //importante para el parcial ?

	        Map<String, Integer> cantidades =
	                new LinkedHashMap<>();

	        for(ElementoQuimico e : elementos) {

	            String formula = e.formula();

	            cantidades.put(
	                formula,
	                cantidades.getOrDefault(
	                    formula, 0) + 1
	            );
	        }

	        String resultado = "";

	        for(String formula : cantidades.keySet()) {

	            resultado += formula;

	            int cantidad =
	                    cantidades.get(formula);

	            if(cantidad > 1) {
	                resultado += cantidad;
	            }
	        }

	        return resultado;
	    }
	    
	    public int pesoMolecular() {
	    	return this.elementos.stream().mapToInt(a -> a.pesoMolecular()).sum();
	    }
	    
	    public int carga() {
	    	return this.elementos.stream().mapToInt(a -> a.carga()).sum();
	    }
	    
	    public boolean esValida() {
	    	return !(this.elementos.stream().allMatch(e -> e.esValida()));
	    } // si todos los elementos son metal (true) no es valida

}
