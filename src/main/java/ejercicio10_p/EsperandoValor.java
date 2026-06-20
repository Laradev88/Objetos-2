package ejercicio10_p;

public class EsperandoValor extends Estado{
	
	public void setValor(double valor, Calculadora c) {
		c.setValorActual(c.getValorActual() + valor); //como agregar resta multi y division? strategy?
		c.setEstado(new Normal());
	}
	
	public void mas(Calculadora c) {
		c.setEstado(new Error());
	}
	
	public String getResultado(Calculadora c) { //codigo repetido en Normal, que hacer?
		return String.valueOf(c.getValorActual());
	}
	
	public void borrar(Calculadora c) {
		c.setValorActual(0);
		c.setEstado(new Normal());
	}

}
