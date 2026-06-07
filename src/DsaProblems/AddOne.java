package DsaProblems;

import java.util.Scanner;

public class AddOne {

    int[] array;

    public AddOne() {
    }

    public void setArray(int[] array) {
        this.array = array;
    }

    public static void main(String[] args) {
        Scanner input= new Scanner(System.in);
        System.out.print("enter num:- ");
        int len= input.nextInt();
        int[] array= new int[len];
        AddOne addOne= new AddOne();
        addOne.setArray(letsArray(array));
        System.out.println(onePlus(array));
    }
    public static int[] letsArray(int[] arr){
        Scanner input= new Scanner(System.in);
        for (int i = 0; i < arr.length; i++) {
            arr[i]=input.nextInt();
        }
        return arr;
    }
    public static int onePlus(int[] arr){
        int total=1;
        for (int i =(arr.length-2),j=10; i>=0 ; i--) {
            total+= arr[i]*j;
            j*=10;
        }
        return total+arr[arr.length-1];
    }
}
