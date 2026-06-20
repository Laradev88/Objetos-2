package ejercicio16_p;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class Excursion {
	private String nombre;
	private LocalDate inicio;
	private LocalDate fin;
	private String puntoEncuentro;
	private double costo;
	private int cupoMinimo;
	private int cupoMaximo;
	private int cupoActual;
	private Estado estado;
	private List<Usuario> inscriptos;
	private List<Usuario> listaDeEspera;
	
	public Excursion(String nombre, LocalDate inicio, LocalDate fin, String puntoEncuentro, double costo,
			int cupoMinimo, int cupoMaximo) {
		this.nombre = nombre;
		this.inicio = inicio;
		this.fin = fin;
		this.puntoEncuentro = puntoEncuentro;
		this.costo = costo;
		this.cupoMinimo = cupoMinimo;
		this.cupoMaximo = cupoMaximo;
		this.cupoActual = 0;
		this.estado = new Provisorio();
		this.inscriptos = new ArrayList<>(); //tengo que tener una lista de inscriptos provisorios? creo que con una sola esta bien
		this.listaDeEspera = new ArrayList<>();
	}
	
	public void setEstado(Estado e) {
		this.estado = e;
	}
	
	public void inscribir(Usuario u) {
		this.estado.inscribir(this, u);
	}
	
	public void agregarInscripto(Usuario u) {
		this.inscriptos.add(u);
	}
	
	public void agregarEspera(Usuario u) {
		this.listaDeEspera.add(u);
	}
	
	public String obtenerInformacion() {
		return"Nombre: " + this.nombre + "\n"+ " Inicio: " + this.inicio + " Fin: " + this.fin + "\n" +
				" Costo: " + this.costo + " Punto de encuentro: " + this.puntoEncuentro + "\n" + this.estado.cantidadFaltante(this);
	}
	
	public String emailsInscriptos() {

		return this.inscriptos.stream().map(i -> i.getEmail()).collect(Collectors.joining(", \n "));
	}
	
 // getters y setters
	public String getNombre() {
		return nombre;
	}

	public LocalDate getInicio() {
		return inicio;
	}

	public LocalDate getFin() {
		return fin;
	}

	public String getPuntoEncuentro() {
		return puntoEncuentro;
	}

	public double getCosto() {
		return costo;
	}

	public int getCupoMinimo() {
		return cupoMinimo;
	}

	public int getCupoMaximo() {
		return cupoMaximo;
	}

	public int getCupoActual() {
		return cupoActual;
	}

	public Estado getEstado() {
		return estado;
	}

	public List<Usuario> getInscriptos() {
		return inscriptos;
	}

	public List<Usuario> getListaDeEspera() {
		return listaDeEspera;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public void setInicio(LocalDate inicio) {
		this.inicio = inicio;
	}

	public void setFin(LocalDate fin) {
		this.fin = fin;
	}

	public void setPuntoEncuentro(String puntoEncuentro) {
		this.puntoEncuentro = puntoEncuentro;
	}

	public void setCosto(double costo) {
		this.costo = costo;
	}

	public void setCupoMinimo(int cupoMinimo) {
		this.cupoMinimo = cupoMinimo;
	}

	public void setCupoMaximo(int cupoMaximo) {
		this.cupoMaximo = cupoMaximo;
	}

	public void setCupoActual(int cupoActual) {
		this.cupoActual = cupoActual;
	}

	public void setInscriptos(List<Usuario> inscriptos) {
		this.inscriptos = inscriptos;
	}

	public void setListaDeEspera(List<Usuario> listaDeEspera) {
		this.listaDeEspera = listaDeEspera;
	}
	
	
	

}
