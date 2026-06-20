package ejercicio8_p;


public class Finished extends Estado {
	
	public void start(ToDoItem item) {
		
	}
	
	public void togglePaused(ToDoItem item) {
		throw new RuntimeException("El objeto ToDoItem no se encuentra en pause o in-progress");

	}
	
	public void finish(ToDoItem item) {
		
	}
	
	@Override
	public void addComment(ToDoItem item,String comment) { //esta bien esta forma? que este metodo este en la clase Estado?

	    throw new RuntimeException("No se puede comentar una tarea finalizada");
	}

}
