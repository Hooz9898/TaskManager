import java.util.Scanner;
public class Main {

    public static void printInstruct (){
        System.out.println("1. Add a Task");
        System.out.println("2. Change the priority of a task");
        System.out.println("3. Extend a task deadline");
        System.out.println("4. Move a task deadline earlier");
        System.out.println("5. Remove a task");
        System.out.println("6. Switch display mode");
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        TaskStorage storage = new TaskStorage();
        boolean showAll = true;
        while (true) {
            if (showAll){
                System.out.println("\nCurrent Tasks: ");
                System.out.println(storage);
            } else{
                System.out.println("\nNew Task: ");
                Task next = storage.getNext();
                if (next == null) {
                    System.out.println("No tasks remaining");
                } else {
                    System.out.println(next);
                }
            }
            printInstruct();
            int choice = Integer.parseInt(input.nextLine());
            if (choice == 1){
                System.out.print("Enter task description: ");
                String description = input.nextLine();
                System.out.println("Enter priority: ");
                int priority = Integer.parseInt(input.nextLine());
                System.out.print("Enter month: ");
                int month = Integer.parseInt(input.nextLine());
                System.out.print("Enter day: ");
                int day = Integer.parseInt(input.nextLine());
                System.out.print("Enter year: ");
                int year = Integer.parseInt(input.nextLine());
                storage.addTask(description, priority, month, day, year);
                }
            else if(choice == 2){
                System.out.println("Enter task index: ");
                int index = Integer.parseInt(input.nextLine());
                System.out.println("Enter priority: ");
                int newPrio = Integer.parseInt(input.nextLine());
                storage.editTaskPriority(index, newPrio);
            }
            else if(choice == 3){
                System.out.println("Enter task index: ");
                int index = Integer.parseInt(input.nextLine());
                System.out.println("Enter how many days to extend: ");
                int extention = Integer.parseInt(input.nextLine());
                storage.extendTaskDeadline(index, extention);
            }
            else if(choice == 4){
                System.out.println("Enter task index: ");
                int index = Integer.parseInt(input.nextLine());
                System.out.println("Enter how many days to move earlier: ");
                int extention = Integer.parseInt(input.nextLine());
                storage.removeTimeTask(index, extention);
            }
            else if(choice == 5){
                System.out.println("Enter task index: ");
                int index = Integer.parseInt(input.nextLine());
                storage.removeTask(index);
            }
            else if(choice == 6){

            }
        }
    }
}