//Power in java
import java.util.Scanner;

public class Power {

    static int calculatePower(int base, int power) {
        int ans = 1;

        for (int i = 1; i <= power; i++) {
            ans *= base;
        }

        return ans;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter base: ");
        int base = sc.nextInt();

        System.out.print("Enter power: ");
        int power = sc.nextInt();

        int result = calculatePower(base, power);

        System.out.println("Answer = " + result);
    }
}