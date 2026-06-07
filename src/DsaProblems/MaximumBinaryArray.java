package DsaProblems;

import java.util.Scanner;

public class MaximumBinaryArray {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("enter size: ");
        int n = input.nextInt();
        Byte[] array = new Byte[n];
        for (int i = 0; i < array.length; i++) {
            array[i] = input.nextByte();
        }
//        for (int i = 0; i < array.length; i++) {
//            System.out.println(array[i]);
//        }
        System.out.println(maximize(array));

    }
    public static int maximize(Byte[] x){
        int maxCount=0 , Count=1;
        if(x.length==0){
            return 0;
        } else {
            for (int i = 1; i <x.length; i++) {
                if(x[i]==x[i-1]){
                    Count++;
                } else {
                    maxCount=Math.max(maxCount,Count);
                  //  System.out.println(maxCount);
                    Count=1;
                }
            }
        }
        return Math.max(maxCount,Count);
    }
}