package ejercicio6_p;

public class VeganoBuilder extends SandwichBuilder{
	@Override
    public void buildPan() {
		sandwich.setPan(new Ingrediente("Pan de semillas",120));
    }

    @Override
    public void buildAderezo() {
    	sandwich.setAderezo(new Ingrediente("salsa criolla",20));
    }

    @Override
    public void buildPrincipal() {
    	sandwich.setPrincipal(new Ingrediente("milanesa de girgolas", 500));
    }

    @Override
    public void buildAdicional() {
    	
    }
}
