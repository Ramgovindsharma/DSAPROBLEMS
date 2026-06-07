package DsaProblems;

public class kthTerm {
    public static void main(String[] args){
        int k,a,b= 5;
        k=3;
        a=5;
        int num= (int)Math.pow(a,b);
        System.out.println(num);
        System.out.println(term(num,k));

    }
    public static int term(int x, int k){
        int num=0;
        int i=0;
        while (i<k){
            num = x%10;
            x/=10;
            i++;
        }
        return num;
    }

}
