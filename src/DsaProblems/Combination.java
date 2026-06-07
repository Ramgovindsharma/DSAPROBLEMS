package DsaProblems;

public class Combination {
    public static void main(String[] args){
        int n= 5;
        int r= 2;
        System.out.println(getCombination(n,r));
    }
    public static float getCombination(int n, int r){
        int np=1;
        int rp=1;
        int rnp=1;
        for (int i = n; i >1 ; i--) {
            if(i<=r){
                np*=i;
                rp*=i;
                rnp*=i;
            } else if (i<=(n-r)) {
                np*=i;
                rp*=i;
            }else{
                np*=i;
            }
        }
        System.out.println(np+"\n"+rp+"\n"+rnp);
        return np/(rp*rnp);
    }
}
