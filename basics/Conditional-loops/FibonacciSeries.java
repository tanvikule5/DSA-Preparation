
import java.util.Scanner;

public class FibonacciSeries {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of terms:");
        int n = sc.nextInt();

        int a = 0, b = 1;
        System.out.println("fibonnaci series:");
        for (int i = 1; i <= n; i++) {
            System.out.print(a+" ");// printing a before updating value 
            int temp = a + b;
            a = b;
            b = temp;
        }
    }
}
/*a = current Fibonacci number
b = next Fibonacci number
temp = newly generated number 




If you print before updating, print a.

If you print after generating the new number, print temp.

*/