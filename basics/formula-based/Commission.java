/*Calculate Commission Percentage
Since the question says "Calculate Commission Percentage", let's assume the user enters:
1.Total Sales Amount
2.Commission Percentage
*/
import java.util.Scanner;

public class Commission {

    static double calculateCommission(double salesAmount,
                                      double commissionPercent) {

        return (salesAmount * commissionPercent) / 100;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter sales amount: ");
        double salesAmount = sc.nextDouble();

        System.out.print("Enter commission percentage: ");
        double commissionPercent = sc.nextDouble();

        double commission =
                calculateCommission(salesAmount, commissionPercent);

        System.out.println("Commission Amount = " + commission);
    }
}