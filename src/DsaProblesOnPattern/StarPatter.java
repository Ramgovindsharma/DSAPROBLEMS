package DsaProblesOnPattern;

public class StarPatter {
    public static void main(String[] args){
        int raw=15;
        print(raw);
    }
    public static void print(int raw){
        for (int i = 1; i <=raw ; i++) {
            for (int j = i; j >0 ; j--) {
                System.out.printf(" *");
            }
            System.out.printf("\n");
        }
    }
}
