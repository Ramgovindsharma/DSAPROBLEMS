package DsaProblems;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class GdcNum implements Callable<Integer> {
    int num1;
    int num2;

    public GdcNum(int num1, int num2) {
        this.num1 = num1;
        this.num2 = num2;
    }

    public void setNum1(int num1) {
        this.num1 = num1;
    }

    public void setNum2(int num2) {
        this.num2 = num2;
    }

    @Override
    public Integer call() throws Exception {
        int x= (num1>num2)?num1:num2;
        int y= (num1>num2)?num2:num1;
        for (int i = x; i >=y; i--) {
            if(num1%i==0 && num2%i==0){
                return i;
            }
        }
        return 1;
    }

    public static void main(String[] args){
        try {
            GdcNum gdcNum= new GdcNum(4,12);
            ExecutorService executors= Executors.newSingleThreadExecutor();
            Future<Integer> future= executors.submit(gdcNum);
            System.out.println("GCD is "+ future.get());
            executors.shutdownNow();
        } catch (Exception e) {
            throw new RuntimeException("not valid");
        }
    }
}
