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
        days += days;
        int maxDays = 31;
        if (month == 4) {maxDays = 30;}
        if (month == 6) {maxDays = 30;}
        if (month == 9) {maxDays = 30;}
        if (month == 11) {maxDays = 30;}
        if(month == 2){
            if(year % 400 == 0) {
                maxDays = 29;
            } else {
                maxDays = 28;
            }
            if (year % 4 == 0 && year % 100 != 0) {
                maxDays = 29;
            } else{
                maxDays = 28;
            }
        }
        if (day > maxDays){
            day -= maxDays;
            month++;
            if (month > 12){
                month = 1;
                year++;
            }
            extend(0);
        }
    }

    public void removeTime(int days){
         day -= days;
         int maxDays = 31;
        if (month == 4) {maxDays = 30;}
        if (month == 6) {maxDays = 30;}
        if (month == 9) {maxDays = 30;}
        if (month == 11) {maxDays = 30;}
        if(month == 2){
            if(year % 400 == 0) {
                maxDays = 29;
            } else {
                maxDays = 28;
            }
            if (year % 4 == 0 && year % 100 != 0) {
                maxDays = 29;
            } else{
                maxDays = 28;
            }
        }
        if (day < 1) {
            month --;
            if (month < 1){
                month = 12;
                year--;
            }
            int previousMonthDays = 31;
            if (month == 4) {previousMonthDays = 30;}
            if (month == 6) {previousMonthDays = 30;}
            if (month == 9) {previousMonthDays = 30;}
            if (month == 11) {previousMonthDays = 30;}
            if(month == 2){
                if(year % 400 == 0) {
                    previousMonthDays = 29;
                } else {
                    previousMonthDays = 28;
                }
                if (year % 4 == 0 && year % 100 != 0) {
                    previousMonthDays = 29;
                } else{
                    previousMonthDays = 28;
                }
            }
            days += previousMonthDays;
            removeTime(0);
        }
    }

    public String toString(){
        return month + "/" + day + "/" + year;
    }

    public int compareTo(DueDate other){

        if(year != other.year){
            return other.year - year;
        }
        if(month != other.month){
            return other.month - month;
        }
        return other.day - day;

    }
}
