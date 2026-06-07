package DsaProblemsOfPuzzle;

import java.util.Arrays;

public class Plane2DSquare {
    double x1;
    double y1;
    double x2;
    double y2;
    double x3;
    double y3;
    double x4;
    double y4;

    public Plane2DSquare(double x1, double y1, double x2, double y2,
                         double x3, double y3, double x4, double y4) {
        this.x1 = x1;
        this.y1 = y1;
        this.x2 = x2;
        this.y2 = y2;
        this.x3 = x3;
        this.y3 = y3;
        this.x4 = x4;
        this.y4 = y4;
    }
    private double Sqrt(double x1, double x2, double y1, double y2){
        return (Math.pow((x1-y1),2)) + (Math.pow((x2 - y2),2));
    }
    private boolean isSquare(){
        // 1 all side should equal.
        // 2 both diagonal should equal.
        // diagonal is double of side
        double[] d= new double[6];
        d[0]= Sqrt(x1,y1,x2,y2);
        d[1]= Sqrt(x1,y1,x3,y3);
        d[2]= Sqrt(x1,y1,x4,y4);
        d[3]= Sqrt(x2,y2,x3,y3);
        d[4]= Sqrt(x2,y2,x4,y4);
        d[5]= Sqrt(x3,y3,x4,y4);
        Arrays.sort(d);

        return d[0]>0 &&
                d[0]==d[1]
                && d[1]==d[2] && d[2]==d[0] && d[0]==d[3] && d[4]==d[5] && d[4]==2*d[0] ;
    }
    public static void main(String[] args){
        Plane2DSquare plane= new Plane2DSquare(20,10,10,20,20,20,10,10 );
        System.out.println(plane.isSquare());
        System.out.println(plane.Sqrt(20,10,10,20));
        System.out.println(plane.Sqrt(20,10,20,20));
        System.out.println(plane.Sqrt(10,20,10,10));

    }
}
