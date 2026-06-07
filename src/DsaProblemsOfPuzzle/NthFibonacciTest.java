package DsaProblemsOfPuzzle;

import java.util.ArrayDeque;
import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class NthFibonacciTest {
    public static void main(String[] args){
        Queue<Integer> queue= new ArrayDeque<>();
        NthFibonacci nth= new NthFibonacci();
        ExecutorService service= Executors.newSingleThreadExecutor();
        service.submit(nth);
        for (int i = 0; i <13; i++) {
            System.out.printf(" "+nth.fibonacci(i));
            queue.add(nth.fibonacci(i));
        }
        System.out.println();
        for (int i = 0; i <3; i++) {
        }
        service.shutdownNow();
    }
}
