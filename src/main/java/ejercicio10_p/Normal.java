package ejercicio10_p;

public class Normal extends Estado{
	
	public void setValor(double valor, Calculadora c) {
		c.setValorActual(valor);
	}
	
	public void mas(Calculadora c) {
		
		//c.setOperacionPendiente("+");
		c.setEstado(new EsperandoValor());
	}
	
	public String getResultado(Calculadora c) {
		return String.valueOf(c.getValorActual());
	}
	
	public void borrar(Calculadora c) {
		c.setValorActual(0);
	}

}
