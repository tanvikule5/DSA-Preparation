//Armstrong Number : equals to the sum of cubes of each digit
import java.util.Scanner;
public class ArmstrongNumber{
    static boolean isArmstrong(int n){
        int original= n;
        int sum=0;

        while(n>0){
            int digit= n%10;
            sum= sum  + digit * digit * digit;
            n=n/10;
        }
        return original == sum;
    }



    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        System.out.println(" enter a number:");
        int n= sc.nextInt();

        if(isArmstrong(n)){
            System.out.println(" Armstrong");
        }else{
            System.out.println(" Not Armstrong");
        }


    }
}