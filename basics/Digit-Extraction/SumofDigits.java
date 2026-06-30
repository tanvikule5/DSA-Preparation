//sum of digits
import java.util.Scanner;
public class SumofDigits{
    static int add(int n){
        int sum=0;
        while(n>0){
            int digit= n%10;
            sum+=digit;
            n= n/10;
        }
        return sum;

    }



    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println(" enter the number:");
        int n= sc.nextInt();
        int sum=add(n);
        System.out.println(" sum of digit is:"+sum);
    }
}