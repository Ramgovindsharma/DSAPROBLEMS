package DsaProblems;

import java.util.*;

public class Binary{

    public static void main(String[] args){
        int binaryNum=001;
//        int value= Integer.parseInt("011");
//        System.out.println(value+"\n");
        int[] num= new int[3];
        queueList(num,binaryNum);
        System.out.println(sumNum(num));
    }
    public static void queueList(int[] x,int num){
        int j=0;
        for (int i = num; i >= 1 ; i/=10) {
            x[j]=  (i%10);
            j++;
        }
        for(int i : x){
            System.out.printf("%d", i);
        }

    }
    public static int sumNum(int[] x){
        System.out.println();
        int num=0;
        int j=0;
        for (int i = 0; i <x.length; i++) {
            //System.out.println((int)Math.pow(2,j));
            int z= (int)Math.pow(2,j);
            num+= x[i]*z;
            j++;
        }
        return num;
    }
}

