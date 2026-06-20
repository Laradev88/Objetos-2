package ejercicio6_p;

public class Director {
	
	public Sandwich construir(SandwichBuilder builder) {

        builder.buildPan();
        builder.buildAderezo();
        builder.buildPrincipal();
        builder.buildAdicional();

        return builder.getSandwich();	
    }
}
