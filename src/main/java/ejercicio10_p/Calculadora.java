package ejercicio10_p;

public class Calculadora {
	private double valorActual;
	private Estado estado;
	
	public Calculadora() {
		this.valorActual = 0; // es necesario?
		this.estado = new Normal();
	}
	
	public void setEstado(Estado estado) {
		this.estado = estado;
	}
	
	public void setValor(double valor) {
		this.estado.setValor(valor, this);
	}
	
	public String resultado() {
		return this.estado.getResultado(this);
	}
	
	public void mas() {
		this.estado.mas(this);
	}
	
	public void borrar() {
		this.estado.borrar(this);
	}

	public void setValorActual(double valor) {
		this.valorActual = valor;	
	}
	
	public double getValorActual() {
		return this.valorActual;
	}
	
	
	/* public void setValorAcumulado(double valor) {
	this.valorAcumulado += valor;
}

public void setOperacionPendiente(String op) {
	this.operacionPendiente = op;
}

public String getOperacionPendiente() {
	return this.operacionPendiente;
}

public void setResultado(String valor) {
		this.resultado = valor;
	}
	
	
	public String getResultado() {
		return this.resultado;
	}
*/


}
