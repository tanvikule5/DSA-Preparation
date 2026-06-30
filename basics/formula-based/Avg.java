import java.util.Scanner;

public class Avg {

    static double calculateAverage(int n, Scanner sc) {
        int sum = 0;

        for (int i = 0; i < n; i++) {
            System.out.print("Enter marks of subject " + (i + 1) + ": ");
            int marks = sc.nextInt();
            sum += marks;
        }

        return (double) sum / n;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of subjects: ");
        int n = sc.nextInt();

        double avg = calculateAverage(n, sc);

        System.out.println("Average Marks = " + avg);
    }
}