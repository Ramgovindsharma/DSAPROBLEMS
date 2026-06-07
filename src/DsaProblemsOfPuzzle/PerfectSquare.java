package DsaProblemsOfPuzzle;

import java.util.LinkedList;
import java.util.Queue;

public class PerfectSquare {

    public static void main(String[] args){
        int num =17;
        System.out.println(isSquare(num));
    }
    public static int isSquare(int num){
        int i=1;
        System.out.println(1);
        for (int j = 2; j <num ; j++) {
            if((int)Math.pow(j,2)<num){
                System.out.println((int)Math.pow(j,2));
                i++;
            }
        }
        System.out.println("total num:- ");
        return i;
    }
}
