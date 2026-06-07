package DsaProblems;

public class fractionAddition {

    public static void main(String[] args){
        int n1=4;
        int d1=5;
        int n2=2;
        int d2=4;
        System.out.println(commonDenominator(d1,d2));
        System.out.println();
        System.out.println(addition(n1,d1,n2,d2));
    }
     public static int  commonDenominator(int d1,int d2){
        int denominator=0;
        int i= (d1>d2)? d1:d2;
        while (i< d1*d2){
            if (i%d1==0 && i%d2==0){
                return i;
            }
            i++;
        }
        return d1*d2;
     }
     public static int addition(int n1,int d1,int n2,int d2){
        int x= n1 * (commonDenominator(d1,d2)/d1);
        int y= n2 * (commonDenominator(d1,d2)/d2);
        return x+y;
     }
}
