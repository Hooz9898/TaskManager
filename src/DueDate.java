public class DueDate implements Comparable<DueDate>{
    private int month;
    private int day;
    private int year;

    public DueDate(int month, int day, int year){
        this.month = month;
        this.day = day;
        this.year = year;
    }

    public void extend(int days){

    }

    public void removeTime(int days){

    }

    public String toString(){
        return month + "/" + day + "/" + year;
    }

    public int compareTo(DueDate other){


        return -1;
    }
}
