//Calculate Average Of N Numbers
import java.util.Scanner;

public class Average {

    static double avg(int n, Scanner sc) {
        int sum = 0;

        for (int i = 0; i < n; i++) {
            int num = sc.nextInt();
            sum += num;
        }

        return (double) sum / n;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter how many numbers: ");
        int n = sc.nextInt();

        System.out.println("Enter " + n + " numbers:");

        double ans = avg(n, sc);

        System.out.println("Average = " + ans);
    }
}

