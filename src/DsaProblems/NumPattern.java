package DsaProblems;

public class NumPattern {

    public static void main(String[] args){
       int num=3;
       printPattern(num);
    }
    public static void printPattern(int num){
        do{

            for (int i = 3; i >=1 ; i--) {
                for (int j = 0; j <num; j++) {
                    System.out.printf(" %d ",i);
                }
            }
            num--;
            System.out.printf(" -1 \n");
        }while (num!=0);
    }
}
