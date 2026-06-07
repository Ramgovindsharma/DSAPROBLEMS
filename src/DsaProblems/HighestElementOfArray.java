package DsaProblems;

import java.util.Scanner;

public class HighestElementOfArray {
    int[] array;

    public HighestElementOfArray(int[] array) {
        this.array = array;
    }
    int numArray(){
        int num=array[0];

        for (int i = 1; i <array.length; i++) {
            if(num<array[i]){
                num=array[i];
            }
        }
        return num;
    }

    public static void main(String[] args) {
       int[] array= new int[5];
       values(array);
       HighestElementOfArray highestElementOfArray= new HighestElementOfArray(array);
        System.out.println(highestElementOfArray
                .numArray());
    }
    public static void values(int[] array){
        Scanner input= new Scanner(System.in);
        for (int i = 0; i < array.length; i++) {
            System.out.print("enter num-: ");
            array[i]=input.nextInt();
        }

    }
}
