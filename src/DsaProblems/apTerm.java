package DsaProblems;

public class apTerm {
    public static void main(String[] args){
        int term=7;
        int[] arr= new int[term];
        apSeries(term,arr);
        System.out.println(Term(arr));

    }
    public static void apSeries(int x,int[] arr){
        int j=0;
        int z=6;
        for (int i = 1; i <=x ; i++) {
            arr[j]=(z);
            z*=2;
            j++;
        }
        for(int z1 : arr){
            System.out.printf(" %d ",z1);
        }
    }
    public static int Term(int[] arr){
        for (int i = 0; i <arr.length; i++) {
            if(arr[i] == (1 + (5 * 2))){
                System.out.println("\n"+arr[i]);
                break;
            }
        }
        return 0;
    }
}
