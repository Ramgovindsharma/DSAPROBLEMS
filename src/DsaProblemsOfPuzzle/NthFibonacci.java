package DsaProblemsOfPuzzle;

import java.util.concurrent.Callable;

 class NthFibonacci implements Callable<Integer> {
     int num;

     public void setNum(int num) {
         this.num = num;
     }

     @Override
    public Integer call() throws Exception {
        int result;

        return 0;
    }
    int fibonacci (int n){
        if(n<=1){
            return n;
        }
        return fibonacci(n-1) + fibonacci(n-2);
    }

}
