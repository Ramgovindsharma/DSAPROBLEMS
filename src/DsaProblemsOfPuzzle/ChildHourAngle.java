package DsaProblemsOfPuzzle;

import java.time.LocalTime;

public class ChildHourAngle extends HourAngle {
    @Override
    int Angle(int m, int n) {
        return (int)Math.ceil(m-n);
    }
    public static void main(String[] args) throws InterruptedException {
        LocalTime localTime= LocalTime.now();
        int h= localTime.getHour();
        int m= localTime.getMinute();
        ChildHourAngle childHourAngle= new ChildHourAngle();
        int H= (int)Math.ceil(30*h + 0.5*m);
        int M= (int)Math.ceil(6*m);
        System.out.println(Math.abs(childHourAngle.Angle(H,M)));
    }
}
