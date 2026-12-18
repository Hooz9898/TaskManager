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
        Task temp = taskList.remove(index);
        temp.setPriority(newPriority); //newPriority bug
        int tempIndex = 0; //compareTo bug cuz temp is int?
        while (tempIndex < taskList.size() && temp.compareTo(taskList.get(tempIndex)) < 0){
            tempIndex++;
        }
        taskList.add(tempIndex, temp);
    }

    public void extendTaskDeadline(int index, int days){
        Task temp = taskList.remove(index);
        temp.extend(days);
        int tIndex = 0;
        while(tIndex < taskList.size() && temp.compareTo(taskList.get(tIndex)) <0){
            tIndex++;
        }
        taskList.add(tIndex,temp);
    }

    public void removeTimeTask(int index, int days){
        Task temp = taskList.remove(index);
        temp.removeTime(days);
        int newIndex = 0;
        while (newIndex < taskList.size() && temp.compareTo(taskList.get(newIndex)) < 0){
            newIndex++;
        }
        taskList.add(newIndex, temp);
    }

    public Task getNext(){
        if(taskList.size() == 0){
            return null;
        }
        return taskList.remove(0);
    }

    public String toString(){
        String finalemente = "";
        for(int i = 0; i< taskList.size(); i++){
            finalemente += taskList.get(i).toString();
            if(i< taskList.size() - 1){
                finalemente += "\n\n";
            }
        }


        return finalemente;
    }
}
