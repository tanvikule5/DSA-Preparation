import java.util.Scanner;

public class pattern5 {

    public static void input() {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            //for (int j = 0; j<n-i; j++) {
            for (int j = 1; j<=n-i+1; j++) {
                System.out.print(j);
            }
            System.out.println();
        }
        sc.close();
    }

    public static void main(String[] args) {
        input();
    }
}