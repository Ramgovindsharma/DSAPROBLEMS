package DsaProblems;

public class RectangleOverlapped {
    public static boolean overLapped(Option l1 , Option r1 , Option l2 , Option r2){
        if(l1.x > r2.x || l2.x > r1.x ){
            return false;
        }
        if( l1.y < r2.y || l2.y < r1.y){
            return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Option l1= new Option(0,10);
        Option r1= new Option(10,0);
        Option l2= new Option(5,5);
        Option r2= new Option(15,0);
        if (overLapped(l1,r1,l2,r2)){
            System.out.print(" rectangle overlapped ");
        } else {
            System.out.printf("rectangle does not overlapped");
        }
    }
}
