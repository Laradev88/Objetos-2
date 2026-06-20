package ejercicio10_p;

public abstract class Estado {
	public abstract void setValor(double valor, Calculadora c);
	public abstract void mas(Calculadora c);
	public abstract String getResultado(Calculadora c);
	public abstract void borrar(Calculadora c);

}
