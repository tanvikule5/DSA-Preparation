//Largest number until user enters 0

import java.util.Scanner;

public class LargestUntilZero {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int largest = Integer.MIN_VALUE;

        while (true) {
            int n = sc.nextInt();

            if (n == 0) {
                break;
            }

            if (n > largest) {
                largest = n;
            }
        }

        System.out.println("Largest = " + largest);
    }
}