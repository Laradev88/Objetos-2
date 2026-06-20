package ejercicio8_p;

public abstract class Estado {

    public abstract void start(ToDoItem item);
    public abstract void togglePaused(ToDoItem item);
    public abstract void finish(ToDoItem item);
    
    public void addComment(ToDoItem item,String comment) { // esta bien que este aca?

        item.addInternalComment(comment);
    }

}
