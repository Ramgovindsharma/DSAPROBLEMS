package DsaProblems;

import java.util.Scanner;

public class PerfectCube {

    public static void main(String[] args){
        Scanner input= new Scanner(System.in);
        System.out.printf("enter num :- ");
        int num= input.nextInt();
        System.out.println(numCubes(num));
    }
    public static int cubeHelped(int num){

        return (int)Math.pow(num,3);
    }
    public static int numCubes(int num){
        int looped=1;
        for (int i = (num/2); i >0 ; i--) {
           if(num!=cubeHelped(i)){
               for (int j = 1; j < i; j++) {
                   if((cubeHelped(i)+cubeHelped(j))==num){
                       System.out.println(cubeHelped(i)+"\n"+cubeHelped(j));
                       looped++;
                   }
               }
           }else{
               System.out.println(cubeHelped(i));
           }
        }
        System.out.println("\n");
        return looped;
    }
}
