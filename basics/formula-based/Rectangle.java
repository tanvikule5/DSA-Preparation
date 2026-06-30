import java.util.Scanner;
public class Rectangle{
    static double area(int l, int b){
        return l * b;
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int l= sc.nextInt();
        int b= sc.nextInt();

        double ans= area(l,b);
        System.out.println("area:"+ans);
    }
}