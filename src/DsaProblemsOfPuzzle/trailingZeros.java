package DsaProblemsOfPuzzle;

import java.util.Scanner;

public class trailingZeros {
    public static void main(String[] args){
        int num=5;
        System.out.println(Zeros(num));
    }
    public static int Zeros(int n){
        int num=1;
        for (int i = 2; i <=n; i++) {
            num*=i;
        }
        return totalZeros(num);
    }
    public static int totalZeros(int num){
        int result=0;
        for (int i = num; i>0; i/=10) {
            if(i%10==0){
                result++;
            }
        }
        return result;
    }

    public static class MoveZeroes {
        public static void main(String[] args) {
            Scanner input= new Scanner(System.in);
            System.out.print("enter value:- ");
            int n= input.nextInt();
            int[] array= new int[n];
            for (int i = 0; i < array.length; i++) {
                array[i]=input.nextInt();
            }
            int zeroesLen= totalZeroes(array);
            int[] temp= new int[zeroesLen];
            print(movingZeroes(array,temp,zeroesLen));
        }
        public static int totalZeroes(int[] array){
            int zero=0;
            for (int i = 0; i < array.length; i++) {
                if(array[i]!=0){
                    zero++;
                }
            }
            return zero;
        }
        public static int[] movingZeroes(int[] arr, int[] temp,int num){
            for (int i = 0, j= 0; i <arr.length; i++) {
                if(arr[i]==0){
                    temp[j]=arr[i];
                    j++;
                }
            }
            for (int i = 0, j=0; i <arr.length; i++) {
                if(arr[i]!=0){
                    arr[j]=arr[i];
                    j++;
                }
            }
            for (int i = num,j=0; i <arr.length; i++) {
                arr[i]=temp[j];
                j++;
            }
            return arr;
        }
        public static void print(int[] arr){
            for (int i = 0; i <arr.length; i++) {
                System.out.println(arr[i]);
            }
        }
    }
}

