package DsaProblems;

import java.util.Scanner;

public class SecondHighestOfArray {
    int[] array;
    public SecondHighestOfArray(int[] array) {
        this.array = array;
    }
    int highestValue(){
        int first=Integer.MIN_VALUE;
        for (int i = 0; i <array.length; i++) {
            if(array[i]>first){
                first=array[i];
            }
        }
        return first;
    }

    int secondLargest(){
        int first= Integer.MIN_VALUE;
        int second= Integer.MIN_VALUE;
        if((array == null || (array.length < 2))){
            throw new IllegalArgumentException("Cann't find element");
        }
        for (int i = 0; i <array.length; i++) {
            if(array[i]>first){
                second=first;
                first=array[i];
            } else if (array[i]>second && array[i]!=first) {
                        second=array[i];
            }
        }
        if(second==Integer.MIN_VALUE){
            throw new IllegalArgumentException("not valued");
        }
        return second;
    }
    int thirdHighest(){
        if(array==null || array.length<3){
            throw new IllegalArgumentException("can not find num ");
        }
        int first=Integer.MIN_VALUE;
        int second=Integer.MIN_VALUE;
        int tempt=Integer.MIN_VALUE;
        for (int i = 0; i <array.length; i++) {
            if(array[i]>second){
                tempt=second;
                second=first;
                first=array[i];
            } else if ((array[i]>tempt && array[i]!=second) && array[i]!=first) {
                      tempt=array[i];
            }
        }
        if(tempt==Integer.MIN_VALUE){
            throw new IllegalArgumentException("not validate");
        }
        return tempt;
    }

    public static void main(String[] args) {
        int[] array= new int[5];
        show(array);
        SecondHighestOfArray secondHighestOfArray= new SecondHighestOfArray(array);
        System.out.println(secondHighestOfArray.highestValue());
        System.out.println(secondHighestOfArray.secondLargest());
        System.out.println(secondHighestOfArray.thirdHighest());
    }
    public static void show(int[] array){
        Scanner input = new Scanner(System.in);
        int i=0;
        while(i!= array.length){
            System.out.print("please enter"+(i+1)+"-: ");
            array[i]= input.nextInt();
            i++;
        }
    }
}
