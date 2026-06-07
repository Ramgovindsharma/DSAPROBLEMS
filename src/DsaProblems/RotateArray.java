package DsaProblems;

import java.util.Scanner;

public class RotateArray {
    int n;
    int[] array;
    int k;

    public RotateArray(int n, int[] array, int k) {
        this.n = n;
        this.array = array;
        this.k = k;
    }
    public int[] reverse(){
        int[] temp= new int[k];
        if(n<k){
            for(int i = 0; i <n-1; i++) {
                for (int j = 0; j <n-1-i; j++) {
                    if(array[j]>array[j+1]){
                        int temporary=array[j];
                        array[j]=array[j+1];
                        array[j+1]=temporary;
                    }
                }
            }
        } else {
            for (int i = 0; i <k; i++) {
                temp[i]=array[i];
            }
            for (int i = k; i <n; i++) {
                array[i-k]=array[i];
            }
            for (int i = 0; i <k; i++) {
                array[i+n -k]=temp[i];
            }
        }
        return array;
    }
    public void printArray(int[] x){
        for (int i = 0; i <x.length; i++) {
            System.out.println(x[i]);
        }
    }
    public static void main(String[] args) {
        Scanner input= new Scanner(System.in);
        System.out.print("enter size :- ");
        int n= input.nextInt();
        int k=6;
        int[] array= new int[n];
        for (int i = 0; i <n; i++) {
            array[i]=input.nextInt();
        }
        RotateArray rotateArray= new RotateArray(n,array,k);
        rotateArray.printArray(rotateArray.reverse());

    }
}
