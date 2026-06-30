//Compound Interest
import java.util.Scanner;

public class CompounInterest {

    static double calculateAmount(double p,
                                  double r,
                                  int t) {

        return p * Math.pow((1 + r / 100), t);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter principal amount: ");
        double p = sc.nextDouble();

        System.out.print("Enter rate (%): ");
        double r = sc.nextDouble();

        System.out.print("Enter time (years): ");
        int t = sc.nextInt();

        double amount = calculateAmount(p, r, t);
        double ci = amount - p;

        System.out.println("Final Amount = " + amount);
        System.out.println("Compound Interest = " + ci);
    }
}