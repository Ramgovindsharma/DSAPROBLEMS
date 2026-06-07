package DsaProblems;

public class dayOfWeek {
    int day;

    public dayOfWeek(int day) {
        this.day = day;
    }

    public void setDay(int day) {
        this.day = day;
    }
    public void DayName(){
        switch (day){
            case 1 :
                System.out.println("Monday"); break;

            case 2 :
                System.out.println("Tuesday"); break;
            case 3 :
                System.out.println("Wednesday"); break;
            case 4 :
                System.out.println("Thursday"); break;
            case 5:
                System.out.println("Friday"); break;
            case 6 :
                System.out.println("Saturday"); break;
            case 7 :
                System.out.println("Sunday"); break;
            default : System.out.println("given wrong date");
        }
    }

    public static void main(String[] args) {
        dayOfWeek dayOfWeek= new dayOfWeek(2);
        dayOfWeek.DayName();
        dayOfWeek.setDay(0);
        dayOfWeek.DayName();
    }
}
