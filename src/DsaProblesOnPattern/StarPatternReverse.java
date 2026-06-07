package DsaProblesOnPattern;

public class StarPatternReverse {

    public static void main(String[] args){
        int raw=15;
        print(raw);
    }
    public static void print(int raw){
        for (int i = raw; i >=1 ; i--) {
            for (int j = i; j >0 ; j--) {
                System.out.printf(" *");
            }
            System.out.printf("\n");
        }
    }
}
