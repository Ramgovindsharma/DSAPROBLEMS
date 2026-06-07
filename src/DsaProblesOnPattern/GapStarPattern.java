package DsaProblesOnPattern;

public class GapStarPattern {
    public static void main(String[] args){
        int raw=5;
        print(raw);
    }
    public static void print(int raw){
        for (int i = 1; i <=raw ; i++) {
            for (int j = raw; j >i ; j--) {
                System.out.printf(" ");
                // \n for more changes
            }
            for (int k = i; k >0 ; k--) {
                System.out.printf("*");
            }
            System.out.printf("\n");
        }
    }
}
