package ejercicio6_p;

public class ClasicoBuilder extends SandwichBuilder{
	
	@Override
    public void buildPan() {
		sandwich.setPan(new Ingrediente("Pan brioche",100));
    }

    @Override
    public void buildAderezo() {
    	sandwich.setAderezo(new Ingrediente("Mayonesa",20));
    }

    @Override
    public void buildPrincipal() {
    	sandwich.setPrincipal(new Ingrediente("Carne ternera", 300));
    }

    @Override
    public void buildAdicional() {
    	sandwich.setAdicional(new Ingrediente("Tomate",80));
    }

}
