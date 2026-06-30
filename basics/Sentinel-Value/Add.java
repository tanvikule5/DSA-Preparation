//Sum of negative, positive even, positive odd numbers
import java.util.Scanner;

public class Add {

    static void sum(Scanner sc) {
        int negativeSum = 0;
        int positiveEven = 0;
        int positiveOdd = 0;

        while (true) {
            int n = sc.nextInt();

            if (n == 0) {
                break;
            }

            if (n < 0) {
                negativeSum += n;
            } else if (n % 2 == 0) {
                positiveEven += n;
            } else {
                positiveOdd += n;
            }
        }

        System.out.println("Sum of negative numbers = " + negativeSum);
        System.out.println("Sum of positive even numbers = " + positiveEven);
        System.out.println("Sum of positive odd numbers = " + positiveOdd);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter numbers (0 to stop):");
        sum(sc);
    }
}