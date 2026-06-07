package DsaProblems;

import java.util.Arrays;

public class sortedArray {
    int[] array={7,8,1,9,0,4};
    int destination;

    public sortedArray(int destination) {
        this.destination = destination;
    }

    public void setDestination(int destination) {
        this.destination = destination;
    }
    public void AscendingArray(){
        for (int i = 0; i <array.length-1; i++) {
            for (int j = 0; j <array.length-1-i ; j++) {
                if(array[j]>array[j+1]){
                    int temp=array[j];
                    array[j]=array[j+1];
                    array[j+1]=temp;
                }
            }
        }
        for (int i = 0; i <array.length ; i++) {
            System.out.println(array[i]);
        }
    }

    public static void main(String[] args) {
        sortedArray rotateArray= new sortedArray(2);
        rotateArray.AscendingArray();
        int[] array={8,7,5,1,2,9};
        Arrays.sort(array);
        System.out.println(Arrays.toString(array));
    }
}
