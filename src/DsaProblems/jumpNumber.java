package DsaProblems;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class jumpNumber {
    public static void  main(String[] args){
        int num=1234567;
        List<Integer> list= new ArrayList<>();
        if(num<10){
            System.out.println("jumping");
        } else{

            isTrue(num,list);
            check(list);
            int j=0;
            for (int i = 0; i <list.size()-1; i++) {

                j++;
                if(list.get(i) - list.get(j) !=1 &&
                        list.get(i) - list.get(j) != (-1)){
                    System.out.println("\n not jumping");
                    break;
                } else {
                    System.out.println("\n jumping ");

                    break;
                }

            }
        }

    }
    public static ArrayList<Integer> isTrue(int x, Collection<Integer> t){

        for (int i = x; i >0; i/=100) {
            for (int j = (i%100); j >0 ; j/=10) {
                t.add(j%10);
            }
        }
        return (ArrayList<Integer>) t;
    }
    public static void check(Collection<Integer> t){
        for (int i : t){
            System.out.printf(" %d ",i);
        }
    }

}
