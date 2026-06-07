package DsaProblems;

import java.util.Scanner;

public class ArrayGroupReverse {      // ERROR  ERROR ERROR ERROR
    public static void main(String[] args) {
        Scanner input= new Scanner(System.in);
        int[] array={1,2,3,4,5,6,7,8};
        System.out.println(array.length);
        int[] newArray= new int[array.length-1];
        int k=3;
        printArray(array,newArray,k);
        for (int i = 0; i < newArray.length; i++) {
            System.out.println(newArray[i]);
        }

    }
    public static void printArray(int[] array , int[] newArray , int k){
        int arrayLen= 2*array.length;
        int i=0;
        int j=0;
        while(j<array.length){
            if(k<=3 && k>0){
                newArray[i]=array[k-1];
                k--;
                i++;
            }if (k>=0) {
                i=3;
                k= 5;
                if(k>=3){
                    newArray[i]=array[k];
                    k--;
                    i++;
                }
            } if(k>=3){
                i=5;
                k=array.length;
                if(k>6){
                    newArray[i]=array[k-1];
                    k--;
                    i++;
                }
            }
             j=j+1;
        }
    }
}
