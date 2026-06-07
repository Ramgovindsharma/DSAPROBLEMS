package DsaProblems;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class lcmNum implements Runnable{
    int num1;
    int num2;

    public lcmNum(int num1, int num2) {
        this.num1 = num1;
        this.num2 = num2;
    }

    @Override
    public void run() {
        for (int i = ((num1>num2) ? num1 : num2); i <=num1*num2 ; i++) {
            if(i%num1==0 && i%num2==0){
                System.out.println(" your LCM :- "+i);
                break;
            }
        }
    }
    public static void main(String[] args) throws InterruptedException{
        lcmNum lcm= new lcmNum(1,7);
        ExecutorService executors= Executors.newSingleThreadExecutor();
        executors.submit(lcm);
        executors.shutdownNow();

    }
}
