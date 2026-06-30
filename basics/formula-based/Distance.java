//Calculate Distance Between Two Points
import java.util.Scanner;
public class Distance{
//Distance = √((x₂ - x₁)² + (y₂ - y₁)²)

    static double calculate(double x1, double x2, double y1, double y2){
        return math.sqrt(
                            (x2-x1)*(x2-x1)+(y2-y1)*(y2-y1)

        );
        
    }

    public static void main(String [] args){
        Scanner sc =new Scanner(System.in);
        System.out.print("Enter x1: ");
        double x1 = sc.nextDouble();

        System.out.print("Enter y1: ");
        double y1 = sc.nextDouble();

        System.out.print("Enter x2: ");
        double x2 = sc.nextDouble();

        System.out.print("Enter y2: ");
        double y2 = sc.nextDouble();

        double distance = calculateDistance(x1, y1, x2, y2);

        System.out.println("Distance = " + distance);
    }
}


