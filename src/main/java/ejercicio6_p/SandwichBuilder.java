package ejercicio6_p;

public abstract class SandwichBuilder {
	protected Sandwich sandwich;

    public SandwichBuilder() {
        this.sandwich = new Sandwich();
    }

    public Sandwich getSandwich() {
        return sandwich;
    }

    public abstract void buildPan();

    public abstract void buildAderezo();

    public abstract void buildPrincipal();

    public abstract void buildAdicional();
}
