package DsaProblemsOfPuzzle;

import java.util.Queue;
import java.util.Scanner;

public class ThreeDivisor {
    public static void main(String[] args){
        Scanner input= new Scanner(System.in);
        int q=3;
        int[] query= new int[q];
        int i=0;
        while (i<query.length){
            System.out.printf(" enter:- ");
            query[i]= input.nextInt();
            i++;
        }
        num(query,q);
    }
    public static void num(int[] query, int q){

        int i=0;
        while (i<q){
//            System.out.println("*"+exactDivisor(query[i]));
            if(exactDivisor(query[i])>0){
                System.out.println(exactDivisor(query[i]));
            }else{
                System.out.println(exactDivisor(query[i]));
            }
            i++;

        }

    }
    public static int exactDivisor(int num){
        int Times=1;
        int result=0;
        for (int i = num; i>3 ; i--) {
            for (int j = 2; j <=i ; j++) {
                if(i%j==0){
                    Times++;
                }
            }
            if(Times==3){
                result+=1;
            } else if(Times>3){
                Times=1;
            } else {
                Times=1;
            }
        }
        return result;
    }
}
