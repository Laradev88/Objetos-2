package ejercicio10_p;

public class Error extends Estado{
	
	public void setValor(double valor, Calculadora c) {
		
	}
	
	public void mas(Calculadora c) {
		
	}
	
	public String getResultado(Calculadora c) {
		return "error";
	}
	
	public void borrar(Calculadora c) { //repite codigo con EsperandoValor
		c.setValorActual(0);
		c.setEstado(new Normal());
	}

}
