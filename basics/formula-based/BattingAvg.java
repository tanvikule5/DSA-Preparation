/*Calculate Batting Average
Batting Average:
= Total Runs Scored in all innings
  ÷
  Number of Times Out

Not based on one match.
Not divided by number of matches.
Divided by dismissals (outs).
*/
import java.util.Scanner;

public class BattingAvg {

    static double calculateAverage(int runs, int outs) {
        return (double) runs / outs;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter total runs: ");
        int runs = sc.nextInt();

        System.out.print("Enter number of times out: ");
        int outs = sc.nextInt();

        double avg = calculateAverage(runs, outs);

        System.out.println("Batting Average = " + avg);
    }
}