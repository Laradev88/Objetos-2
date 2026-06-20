package ejercicio8_p;

import java.time.LocalDateTime;

public class Pending extends Estado {
	
	public void start(ToDoItem item) {
		item.setInicio(LocalDateTime.now()); //va aca, no?
		
		item.setEstado(new InProgress());
	}
	
	public void togglePaused(ToDoItem item) {
		throw new RuntimeException("El objeto ToDoItem no se encuentra en pause o in-progress");

	}
	
	public void finish(ToDoItem item) { //esta bien representar el "no hace nada" asi?
		
	}
	
}
