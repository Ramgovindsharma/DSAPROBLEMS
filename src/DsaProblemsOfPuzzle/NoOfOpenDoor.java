package DsaProblemsOfPuzzle;

import java.util.ArrayList;
import java.util.List;

public class NoOfOpenDoor {

    public static void main(String[] args){
        int num=100;
        List<Integer> result=getList(num);
        System.out.println(result);
    }
    public static List<Integer> getList( int n){
        List<Integer> result=new ArrayList<>();
        for (int i = 1; i*i <=n; i++) {
            result.add(i*i);
        }
        return result;
    }
}
