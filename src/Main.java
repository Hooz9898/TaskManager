//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.printf("Hello and welcome!");

        for (int i = 1; i <= 5; i++) {
            //TIP Press <shortcut actionId="Debug"/> to start debugging your code. We have set one <icon src="AllIcons.Debugger.Db_set_breakpoint"/> breakpoint
            // for you, but you can always add more by pressing <shortcut actionId="ToggleLineBreakpoint"/>.
            System.out.println("i = " + i);
        }

        //*Repo: TaskManager
        //Project: TaskManager
        //
        //
        //
        //DueDate implements Comparable<DueDate>
        //month: int
        //
        //day: int
        //
        //year: int
        //DueDate(int month, int day, int year)
        //
        //void extend( int days)
        //
        //void removeTime( int days)
        //
        //String toString()
        //
        //int compareTo(DueDate other)
        //
        //Notes:
        //Make sure months and days stay valid after extending or removing time. There are 12 months in the year (1-12).
        //January, March, May, July, August, October, and December have 31 days.
        //April, June, September, and November have 30 days
        //February has 29 days if the year is divisible by 400 or (4 and not 100), and 28 if not
        //
        //2/27/2000 extended by 2 days becomes 2/29/2000
        //2/27/1900 extended by 2 days becomes 3/1/1900
        //12/30/2026 extended by 3 days 1/2/2027
        //
        //A DueDate is greater if its deadline is earlier. They are equal if they represent the exact same date.
        //9/1/25 is greater than 12/2/26
        //1/1/27 is less than 12/16/26
        //
        //toString will result in month/day/year: "9/1/2027"
        //
        //
        //
        //Task implements Comparable<Task>
        //description: String
        //
        //priority: int
        //
        //deadline: DueDate
        //Task(String description, int priority, int month, int day, int year)
        //
        //void extend(int days)
        //
        //void removeTime(int days)
        //
        //void setPriority(int priority)
        //
        //int getPriority()
        //
        //int compareTo(Task other)
        //
        //String  toString()
        //
        //Notes:
        //A task is greater based on its priority. In the event that two Tasks have the same priority, use the deadlines to compare them.
        //
        //toString will result in
        //description: priority
        //Due: deadline
        //
        //
        //Major: 300
        //Due: 12/16/2026
    }
}