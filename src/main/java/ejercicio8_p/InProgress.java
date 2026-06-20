package ejercicio8_p;

import java.time.LocalDateTime;

public class InProgress extends Estado {
	
	public void start(ToDoItem item) {
		
	}
	
	public void togglePaused(ToDoItem item) {
		item.setEstado(new Paused());
	}
	
	public void finish(ToDoItem item) {
		item.setEstado(new Finished());
		
		item.setFin(LocalDateTime.now());
	}

}
