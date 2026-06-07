package DsaProblems;

public class MaxArray {

    public static void main(String[] args){
        int[] array={4,8,1,0,2,10};
        System.out.println(maxElement(array));
    }
    public static int maxElement(int[] array){
        int num=(array[0]>array[1])?array[1] : array[0];
        for (int i = 1; i < array.length; i++) {
            if(num<array[i]){
                num=array[i];
            }
        }
        return num;
    }

}
