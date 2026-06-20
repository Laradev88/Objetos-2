package ejercicio6_p;

public class Sandwich {
	private Ingrediente pan;
    private Ingrediente aderezo;
    private Ingrediente principal;
    private Ingrediente adicional;

    public void setPan(Ingrediente pan) {
        this.pan = pan;
    }

    public void setAderezo(Ingrediente aderezo) {
        this.aderezo = aderezo;
    }

    public void setPrincipal(Ingrediente principal) {
    	this.principal = principal;
    }

    public void setAdicional(Ingrediente adicional) {
    	this.adicional = adicional;
    }

    public int precio() { //ver mejor forma de implementar

        int total = 0;

        if(pan != null) {
            total += pan.getPrecio();
        }

        if(aderezo != null) {
            total += aderezo.getPrecio();
        }

        if(principal != null) {
            total += principal.getPrecio();
        }

        if(adicional != null) {
            total += adicional.getPrecio();
        }

        return total;
    }

}
