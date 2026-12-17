import java.util.LinkedList;
public class TaskStorage {
    private LinkedList<Task> taskList;

    public TaskStorage(){
        taskList = new LinkedList<Task>();
    }

    public void addTask(String description, int priority, int month, int day, int year){

    }

    public void removeTask(int index){
        taskList.remove(index);
    }

    public void editTaskPriority(int index, int days){

    }

    public void removeTimeTask(int index, int days){

    }

    public Task getNext(){


    }

    public String toString(){
        return " ";
    }
}
