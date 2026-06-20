package ejercicio8_p;

import java.time.LocalDateTime;

public class Paused extends Estado {
	
	public void start(ToDoItem item) {
		
	}
	
	public void togglePaused(ToDoItem item) {
		item.setEstado(new InProgress());
	}
	
	public void finish(ToDoItem item) { //esta bien que este en inProgress y Paused? ya que puede finalizar en ambos
		item.setEstado(new Finished());
		
		item.setFin(LocalDateTime.now());
	}
}
