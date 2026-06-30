import java.util.Scanner;
public class SimpleInterest {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.println("enter principal value:");
        int P= sc.nextInt();
        System.out.println("enter rate:");
        double R= sc.nextDouble();
        System.out.println("enter time required:");
        int T=sc.nextInt();

        System.out.println("Simple interest:"+(P*R*T/100));

        /* double SI= P*R*T/100;
        System.out.println("SIMPLE INTEREST:"+SI);

         */

    }
}
