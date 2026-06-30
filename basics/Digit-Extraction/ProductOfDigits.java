import java.util.Scanner;

public class ProductOfDigits {

    static int product(int n) {
        int product = 1;

        while (n > 0) {
            int digit = n % 10;
            product *= digit;
            n = n / 10;
        }

        return product;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        int ans = product(n);

        System.out.println("Product of digits = " + ans);
    }
}