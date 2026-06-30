import java.util.Scanner;

public class pattern12 {

    public static void input() {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
             
            for (int j = 1; j<=i; j++) {
                System.out.print(j);

            }
            
            for (int j = 1; j<=(n*2)-(2*i); j++) {
                System.out.print(" ");
            }
            for (int j = i; j>=1; j--) {
                System.out.print( j);
            }

            System.out.println();
        
        }

        sc.close();
        
        }
        
    
    public static void main(String[] args) {
        input();
    }
    
}