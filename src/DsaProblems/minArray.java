package DsaProblems;

public class minArray {
    public static void main(String[] args){
        int[] array= {4,5,4,8,3,1};
        System.out.println(minElement(array));
    }
    public static int minElement(int[] array){
        int num=(array[0]>array[1])?array[0] : array[1];
        for (int i = 1; i < array.length; i++) {
            if(num>array[i]){
                num=array[i];
            }
        }
        return num;
    }
}
