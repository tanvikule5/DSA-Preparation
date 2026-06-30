import java.util.Scanner;
public class Circle{
 static double area(int radius){

    return 3.14*radius*radius;
   }
 public static void main(String args[]){
    Scanner sc=new Scanner(System.in);
    System.out.print("enter radius");
    int radius= sc.nextInt();

    double ans= area(radius);
    System.out.println("Area="+ans);
 }
}
//using datatype void and other datatype use 