/*Future Investment Value means:

How much your invested money will become after earning interest for some time.*/import java.util.Scanner;

public class Investment {

    static double futureValue(double principal,
                              double rate,
                              int years) {

        return principal *
               Math.pow((1 + rate / 100), years);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter investment amount: ");
        double principal = sc.nextDouble();

        System.out.print("Enter interest rate (%): ");
        double rate = sc.nextDouble();

        System.out.print("Enter number of years: ");
        int years = sc.nextInt();

        double value =
                futureValue(principal, rate, years);

        System.out.println(
                "Future Investment Value = ₹" + value);
    }
}