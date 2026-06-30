import java.util.Scanner;

public class pattern13 {

    public static void input() {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number: ");
        int n = sc.nextInt();
        int sum=1;
        for (int i = 1; i <= n; i++) {
            
            for (int j = 1; j<=i; j++) {
                System.out.print(sum + " ");
                sum++;

            }
            
            System.out.println();
        
        }

        sc.close();
        
        }
        
    
    public static void main(String[] args) {
        input();
    }
    
}