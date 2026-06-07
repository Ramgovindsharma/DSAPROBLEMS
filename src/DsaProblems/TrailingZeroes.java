package DsaProblems;

public class TrailingZeroes {
    int n;

    public TrailingZeroes(int n) {
        this.n = n;
    }
    public long factorial(){
        long result=1;
        for (int i = 2; i <=n; i++) {
            result*=i;
        }
        return result;
    }
    int zeroes(long value){
        int count=0;
        long i=value;
        while(i>=10){
            if(i%10==0){
                count=count+1;
            }
            i=i/10;
        }
        return count;
    }

    public static void main(String[] args) {
        TrailingZeroes trailingZeroes= new TrailingZeroes(5);
        System.out.println(trailingZeroes.factorial());
        System.out.println(trailingZeroes.zeroes(trailingZeroes.factorial()));
    }
}