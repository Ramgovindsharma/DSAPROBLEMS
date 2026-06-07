package DsaProblems;

public class PrimeNumber {
    public static void main(String[] args){
        int num =2;
        isTrue(num);
    }
    public static void isTrue(int num){
        if(checked(num)){
            System.out.println("Yes it is prime ");
        } else {
            System.out.println("it is not a prime");
        }
    }
    public static boolean checked(int num){
        if(num<2){
            return false;
        } else {
            for (int i = 2; i <num; i++) {
                if(num%i==0){
                    return false;
                }
            }
        }
        return true;
    }
}
