package DsaProblems;

public class NthValueOfM {
    public static void main(String[] args){
        int n=3;
        int m=9;
        if(isTrue(n,m)==1){
            System.out.println("N is Nth root of M ");
        } else {
            System.out.println(" N is not Nth root of M");
        }

    }
    public static int isTrue(int n, int m){
        for (int i = 2; i <m ; i++) {
            if((int)Math.pow(i,n)==m && (int)Math.pow(i,n)<=m){
                return 1;
            }
        }
        return -1;
    }
}
