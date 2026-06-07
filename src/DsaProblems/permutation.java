package DsaProblems;

public class permutation{
    public static void main(String[] args){
        int n= 5;
        int r= 2;
        System.out.println(getPermutation(n,r));
    }
    public static float getPermutation(int n, int r){
        int np= 1;
        int rp= 1;
        for (int i = n; i >1 ; i--) {
            if(i<= (n-r)){
                np *=i;
                rp *=i;
            } else{
                np *=i;
            }
        }
        System.out.println(np+"\n"+rp);
        return (np/rp);
    }
}
