package DsaProblems;

public class GcdArray {

    public static void main(String[] args){
        int[] arr={4,2,8,9};
        if(arr.length==0){
            System.out.println(0);
        }else {
            System.out.println(GcdFind(arr));
        }
    }
    public static int gcdChecker(int a, int b){
        while (b!=0){
            int temp = b;
            b= a%b;
            a= temp;
        }
        return a;
    }
    public static int GcdFind(int[] arr){
        int result= arr[0];
        for (int i = 1; i < arr.length; i++) {
            result = gcdChecker(result,arr[i]);
        }
        if (result==1){
            return 1;
        }
        return result;
    }
}
