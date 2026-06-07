package DsaProblems;

import java.util.Scanner;

public class closestNumber {

    public static void main(String[] args){
        Scanner input= new Scanner(System.in);
        System.out.print("enter n:- ");
        int n= input.nextInt();
        System.out.print("enter m:- ");
        int m= input.nextInt();
        int terms= (n/m) +1;
        int[] arr1 = new int[terms];
        print(arr(terms,m,arr1));
        System.out.println(absoluteTrue(arr1,n));;
    }
    public static int[] arr(int t, int m, int[] arr){
        int j=0;
        int z=m;
        System.out.println(t);
        for (int i = 1; i <=t; i++) {
            arr[j]=(z);
            z+=m;
            j++;
        }
        return arr;
    }
    public static void print(int[] arr){
        for(int i : arr){
            System.out.printf(" %d ",i);
        }
    }
    public static int absoluteTrue(int[] arr1,int n){


        int num1= arr1[arr1.length-1];
        int num2= arr1[arr1.length-2];
        if((n-num2) > (num1-n)) {
            System.out.println();
            return num1;
        }
        System.out.println();
        return num2;
    }
}
