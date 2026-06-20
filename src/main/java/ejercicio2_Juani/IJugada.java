package ejercicio2_Juani;

public interface IJugada {
	public Resultado jugar(IJugada jugada);
    public Resultado contraPapel();
    public Resultado contraPiedra();
    public Resultado contraTijera();

}
