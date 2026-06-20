package ejercicio6_p;

public class SinTaccBuilder extends SandwichBuilder{
	@Override
    public void buildPan() {
		sandwich.setPan(new Ingrediente("Pan de chipa",150));
    }

    @Override
    public void buildAderezo() {
    	sandwich.setAderezo(new Ingrediente("salsa tartara",18));
    }

    @Override
    public void buildPrincipal() {
    	sandwich.setPrincipal(new Ingrediente("Carne de pollo", 250));
    }

    @Override
    public void buildAdicional() {
    	sandwich.setAdicional(new Ingrediente("verduras grilladas",200));
    }
}
