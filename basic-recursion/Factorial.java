//factorial of given number
import java.util.Scanner;
public class Factorial{

    public static int recursion(int n){

        if(n==0){
            return 1;
        }
        return n * recursion(n-1);
}
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.println("enter n:");
        int n= sc.nextInt();

        System.out.println(recursion(n));
    }
}
