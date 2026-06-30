/*Calculate CGPA
CGPA stands for Cumulative Grade Point Average.
It is the average of the grade points obtained in all subjects/semesters.
*/
import java.util.Scanner;

public class Cgpa {

    static double calculateCGPA(int n, Scanner sc) {
        int sum = 0;

        for (int i = 0; i < n; i++) {
            int gradePoint = sc.nextInt();
            sum += gradePoint;
        }

        return (double) sum / n;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of subjects: ");
        int n = sc.nextInt();

        System.out.println("Enter grade points:");

        double cgpa = calculateCGPA(n, sc);

        System.out.println("CGPA = " + cgpa);
    }
}