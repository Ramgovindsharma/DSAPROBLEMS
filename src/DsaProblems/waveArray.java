package DsaProblems;

import java.util.Scanner;

public class waveArray {

    int[] array;

    public waveArray() {

    }

    public void setArray(int[] array) {
        this.array = array;
    }

    public static void main(String[] args) {
        Scanner input= new Scanner(System.in);
        System.out.print("enter length:- ");
        int x= input.nextInt();
        int[] array= new int[x];
        waveArray waveArrayIs= new waveArray();
        waveArrayIs.setArray(arrayElement(array));
        print(sortedArray(array));
        System.out.println();
        print(wavingArray(sortedArray(array)));
    }
    public static int[] arrayElement(int[] arr){
        Scanner input= new Scanner(System.in);
        for (int i = 0; i <arr.length; i++) {
            arr[i]=input.nextInt();
        }
        return arr;
    }
    public static int[] sortedArray(int[] arr){
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr.length-1; j++) {
                if(arr[j]>arr[j+1]){
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
            }
        }
        return arr;
    }
    public static int[] wavingArray(int[] arr){
        if(arr.length%2==0){
            int i=0;
            while (i< arr.length){
                int temp= arr[i+1];
                arr[i+1]=arr[i];
                arr[i]=temp;
                i=i+2;
            }
        } else {
            int i=0;
            while (i< arr.length-1){
                int temp=arr[i+1];
                arr[i+1]=arr[i];
                arr[i]=temp;
                i=i+2;
            }
        }
        return arr;
    }
    public static void print(int[] arr){
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
    }
}
