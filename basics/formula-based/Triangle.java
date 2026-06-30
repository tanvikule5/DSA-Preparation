import java.util.Scanner;
public class Triangle{
    static double area(int b, int h){
        return 0.5* b * h;//1/2*b*h; //cant use 1/2 cause in integer division 1/2 =0
        }
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        int b= sc.nextInt();
        int h= sc.nextInt();

        double ans= area(b,h);
        System.out.println("area:"+ans);
    }
}