package DsaProblems;

public class PerfectNum {
    public static void main(String[] args){
        int num=6;
        if(isTrue(num)==true){
            System.out.println("true");
        } else{
            System.out.println("false");
        }
    }
    public static boolean isTrue(int n){
        int num=0;
        int i=1;
        while (i<n){
            if(n%i==0){
                num+=i;
            }
            i++;
        }
        if (n==num) {
            return true;
        }
        return false;
    }
}
