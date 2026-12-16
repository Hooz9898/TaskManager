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
        String[] arr = {"January, February, March, April, May, June, July, August, September, October, November, December"};
        int[] doy = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};

        day += days;

        if(month == 1 || month == 3 || month == 5 || month == 7 || month == 8 || month == 10){
            if (day % 31 > 1){
                int plus = day % 31;
                month += plus;
                day =
            }
        }

    }

    public void removeTime(int days){

    }

    public String toString(){
        return month + "/" + day + "/" + year;
    }

    public int compareTo(DueDate other){

        if (DueDate)

        return 0;
    }
}
