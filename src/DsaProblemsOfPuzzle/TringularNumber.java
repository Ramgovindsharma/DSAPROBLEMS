package DsaProblemsOfPuzzle;

public class TringularNumber {
    int num;

    public TringularNumber(int num) {
        this.num = num;
    }
    TringularNumberIs <Integer> tringularNumberIs= num1 ->{
        if(num1==1){
            return 1;
        }
        try{
             int result=0;
           // int result=10/0;

            for (int i = 1; i <=(num1/2) ; i++) {
                result+=i;
            }
            if(result==num1){
                return 1;
            }
        } catch (Exception e) {
            System.out.println("some wrong");
        }
        return 0;
    };
    public static void main(String[] args){
         TringularNumber tri= new TringularNumber(11);
        System.out.println(tri.tringularNumberIs.check(tri.num));
    }
}
