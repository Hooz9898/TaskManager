import java.util.LinkedList;
public class TaskStorage {
    private LinkedList<Task> taskList;

    public TaskStorage(){
        taskList = new LinkedList<Task>();
    }

    public void addTask(String description, int priority, int month, int day, int year){
        Task newwTask = new Task(description, priority, month, day, year);
        int index = 0;
        while(index < taskList.size() && newwTask.compareTo(taskList.get(index))< 0){
            index++;
        }
        taskList.add(index, newwTask);
    }

    public void removeTask(int index){
        taskList.remove(index);
    }

    public void editTaskPriority(int index, int newPriority){
        Task tempTask = taskList.remove(index);
        tempTask.setPriority(newPriority); //newPriority bug
        int temp = 0; //compareTo bug cuz temp is int?
        while (temp < taskList.size() && temp.compareTo(taskList.get(temp)) < 0){
            temp++;
        }
    }

    public void extendTaskDeadline(int index, int days){

    }

    public void removeTimeTask(int index, int days){

    }

    public Task getNext(){


    }

    public String toString(){
        return " ";
    }
}
