public class Task implements Comparable<Task>{
    private String description;
    private int priority;
    private DueDate deadline;

    public Task(String description, int priority, int month, int day, int year){
        this.description = description;
        this.priority = priority;
        deadline = new DueDate(month, day, year);
    }

    public void extend(int days){
        deadline.extend(days);
    }

    public void removeTime(int days){
        deadline.removeTime(days);
    }

    public void setPriority(int priority){
        this.priority = priority;
    }

    public int getPriority(){
        return priority;
    }

    public int compareTo(Task other) {
        if (priority != other.priority) {
            return priority - other.priority;
        }
        return deadline.compareTo(other.deadline);
    }

    public String toString(){

        return "TaskName: " + priority + "\n" + "Due: " + deadline;
    }


}
