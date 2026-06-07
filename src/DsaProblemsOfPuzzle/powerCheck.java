package DsaProblemsOfPuzzle;

public class powerCheck {
    public static void main(String[] args){
       int q=2;
       int num=8;
        System.out.println(check(q,num));
    }
    public static boolean check(int q, int num){
        if(q==1){
            return false;
        }
        int i=2;
        while (i<num/2){
            if(Math.pow(q,i)==num){
                return true;
            }
            i++;
        }
        return false;
    }
}
