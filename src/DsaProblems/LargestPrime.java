package DsaProblems;

import java.util.Collection;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class LargestPrime {
    public static void main(String[] args){
        Scanner input= new Scanner(System.in);
        System.out.printf("enter num;- ");
        int num= input.nextInt();
        LinkedList<Integer> queue= new LinkedList<>();
        System.out.println(LargePrimeNum(queue,num));
    }
    public static int LargePrimeNum(Collection<Integer> val, int n){
        int i=2;
        do{
            if(n%i!=0){
                i++;
            }else {
                val.add(i);
                n/=i;
            }
        }while (n!=1);
        for( int j : val){
            System.out.println(j);
        }
        System.out.println("\nlargest prime num is:- ");
        return i;
    }
}
