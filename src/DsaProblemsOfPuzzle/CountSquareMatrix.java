package DsaProblemsOfPuzzle;

import java.io.PrintStream;
import java.util.Scanner;

public abstract class CountSquareMatrix {
    abstract void printMatrix();
}
class Child extends CountSquareMatrix{
    Scanner input= new Scanner(System.in);
    int m;
    int n;

    public void setN(int n) {
        this.n = n;
    }

    public void setM(int m) {
        this.m = m;
    }
    @Override
    void printMatrix() {
        int[][] array= new int[2][2];
        for (int i = 0; i <2; i++) {
            for (int j = 0; j <2; j++) {
                System.out.print(" enter value of "+(i+1)+""+(j+1)+": ");
                array[i][j]=input.nextInt();
            }
        }
        for(int[] i: array){
            for(int j: i){
                System.out.printf(j+" \t4");
            }
            System.out.println();
        }
    }
    public static void main(String[] args){
        Child c= new Child();
        c.setM(2);
        c.setN(2);
//        c.printMatrix();
//        System.out.println();
        System.out.println(show(4,3));
    }
    static int show(int m, int n){
        int result=0;
        int i=1;
        while (m>0 || n>0){
            m= m-i+1;
            n= n-i+1;
            result+= (m)*(n);
            i++;
        }
        return result;
    }
}
