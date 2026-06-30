/*Calculate Depreciation of Value
(Depreciation means a decrease in the value of something over time.)
Time passes
      ↓
Value decreases
      ↓
This decrease is called depreciation.

You can remember it as:

Appreciation = Value increases 📈
Depreciation = Value decreases 📉
*/
import java.util.Scanner;

public class Depreciation {

    static double calculateValue(double originalValue,
                                 double rate,
                                 int years) {

        return originalValue *
               Math.pow((1 - rate / 100), years);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter original value: ");
        double originalValue = sc.nextDouble();

        System.out.print("Enter depreciation rate (%): ");
        double rate = sc.nextDouble();

        System.out.print("Enter number of years: ");
        int years = sc.nextInt();

        double value =
                calculateValue(originalValue, rate, years);

        System.out.println("Depreciated Value = " + value);
    }
}