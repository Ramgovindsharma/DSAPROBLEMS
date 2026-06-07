package DsaProblems;

import java.util.Scanner;

public class ReversedArray {
    int[] array;

    public ReversedArray(int[] array) {
        this.array = array;
    }
    void show(){
        for(int i=5; i>=0; i--){  // array work on specific number
            System.out.println(array[i]);
        }
    }
    public static void main(String[] args) {
        int[] array= {8,7,1,5,9,10};
        ReversedArray reversedArray= new ReversedArray(array);
        reversedArray.show();
    }

}
