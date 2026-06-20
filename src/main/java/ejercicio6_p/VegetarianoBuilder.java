package ejercicio6_p;

public class VegetarianoBuilder extends SandwichBuilder{
	@Override
    public void buildPan() {
		sandwich.setPan(new Ingrediente("Pan con semillas",120));
    }

    @Override
    public void buildAderezo() {
    	
    }

    @Override
    public void buildPrincipal() {
    	sandwich.setPrincipal(new Ingrediente("provoleta grillada", 200));
    }

    @Override
    public void buildAdicional() {
    	sandwich.setAdicional(new Ingrediente("berenjenas",100));
    }
}
