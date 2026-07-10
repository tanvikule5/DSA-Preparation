//sum of first n numbers 
import java.util.Scanner;
public class Sum{
     
     public static int recursion(int n)
     {
        if(n==0){
            return 0;
        }
        return n + recursion(n-1);

     }
     


public static void main(String args[]){
 Scanner sc =new Scanner(System.in);
 System.out.println("enter number you want to print:");
 int n = sc.nextInt();


 System.out.println(recursion(n));
 

}
}
/*What does static mean?

static means:

The method or variable belongs to the class, not to an object.