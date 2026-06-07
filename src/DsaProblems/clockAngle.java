package DsaProblems;

import java.time.LocalTime;
import java.util.Scanner;

public class clockAngle {
    int h;
    int m;

    public clockAngle(int h, int m) {
        this.h = h;
        this.m = m;
    }

    int hours(){

        return  ((h%12)*30); // (H*30) + 11/2*M
    }
    int minutes(){
        return (int)(m*5.5);
    }
    int exteriorAngle(){
        return Math.abs(hours() - minutes());
    }
    int interiorAngle(){
        //System.out.printf("%d\t\t",exteriorAngle());
        return ( 360 - exteriorAngle());
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print(" please enter:- ");
        int h= input.nextInt();
        int m= input.nextInt();
        LocalTime localTime= LocalTime.of(h,m);
        System.out.println(localTime);
        clockAngle clockAngle= new clockAngle(h,m);
        System.out.println(clockAngle.interiorAngle());
    }
}
