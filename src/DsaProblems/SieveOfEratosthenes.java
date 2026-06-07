package DsaProblems;

import java.util.Collection;
import java.util.LinkedList;
import java.util.Queue;

public class SieveOfEratosthenes {
    public static void main(String[] args){
        int num= 10;
        Queue<Integer> queue= new LinkedList<>();
        give(queue,num);
    }
    public static void give(Collection<Integer> val, int num){
        for(int i=2; i<=num;i++){
            if(getter(i)){
                val.add(i);
            }
        }
        for (int j : val){
            System.out.println(j);
        }
    }
    public static boolean getter(int num){
        if(num<2){
            return false;
        }else {
            for (int i = 2; i <num ; i++) {
                if(num%i==0){
                    return false;
                }
            }
        }
        return true;
    }
}
