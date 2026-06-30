import java.util.Scanner;

public class pattern1 {

    public static void input() {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number: ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print("x ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        input();
    }
}