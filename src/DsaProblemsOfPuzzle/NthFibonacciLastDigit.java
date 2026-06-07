package DsaProblemsOfPuzzle;

public class NthFibonacciLastDigit {
    public int fibonacci(int n){
        if(n<=0){
            return n;
        }
         return fibonacci(n-1)+fibonacci(n-2);
    }
}
class child extends NthFibonacci{
    int num;
    int term =5;

    public child(int num) {
        this.num = num;
    }
    public static void main(String[] args){
        child c= new child(7);
        for (int i = 0; i <c.num; i++) {
            System.out.printf(" "+c.fibonacci(i));
        }
        System.out.println();
        for (int i = 1; i <c.num; i++) {
            if(i==c.term){
                System.out.println(c.fibonacci(i)%10);
            }
        }
    }
}
