package DsaProblems;

import java.util.*;

public class PrimePair {
   public static void main(String[] args) {
       Scanner input= new Scanner(System.in);
       System.out.printf("Enter :- ");
       int limit= input.nextInt();
       for (int i = 2; i <=limit-2 ; i++) {
           if(isPrime(i) && isPrime(i+2)){
               System.out.println("("+i+" "+(i+2)+")");
           }
       }
   }
   public static boolean isPrime(int num){
       if(num<2){ return false;}
       for (int i = 2; i <=Math.sqrt(num); i++) {
              if(num%i==0){
                  return false;
              }
       }
       return true;
   }
}