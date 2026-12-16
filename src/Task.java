public class Task implements Comparable<Task>{
    private String description;
    private int priority;
    private DueDate deadline;

    public Task(String description, int priority, int month, int day, int year){
        this.description = description;
        this.priority = priority;
        deadline(month, day, year);
    }

    public void extend(int days){

    }

    public void removeTime(int days){

    }

    public void setPriority(){

    }

    public int getPriority(){
        return priority;
    }

    public int compareTo(Task other){

        return -1;
    }

    public String toString(){

        return "TaskName: " + priority + "\n" + "Due: " + deadline;
    }


}
