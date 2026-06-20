package ejercicio8_p;

import java.time.Duration;
import java.time.LocalDateTime;

public class ToDoItem {
	private String name;
	private String comment;
	private Estado estado;
	
	private LocalDateTime inicio;
	private LocalDateTime fin;
	
	public ToDoItem(String name) {
		this.name = name;
		this.estado = new Pending();
	}
	
	public void setEstado(Estado estado) {
		this.estado = estado;
	}

	public void start() {
		this.estado.start(this);
	}
	
	public void togglePaused() {
		this.estado.togglePaused(this);
	}
	
	public void finish() {
		this.estado.finish(this);
	}
	
	public Duration workedTime() {

	    if (this.inicio == null) {
	    	throw new RuntimeException("La tarea todavía no inició");
	    }

	    if (this.fin == null) {

	        return Duration.between(this.inicio,LocalDateTime.now());
	    }

	    return Duration.between(this.inicio, this.fin);
	}
	
	
	public void addComment(String comment) { 
		 this.estado.addComment(this, comment);
	}
	 
	public void addInternalComment(String comment) { //esta bien asi? o mucha ida y vuelta de mensajes?
		this.comment += comment;
	}
	
	public void setInicio(LocalDateTime inicio) {
	    this.inicio = inicio;
	}

	public void setFin(LocalDateTime fin) {
	    this.fin = fin;
	}
}
