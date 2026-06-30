//palindrome number
import java.util.Scanner;
public class Palindrome{
    static boolean isPalindrome(int n){
        int original=n;
        int rev=0;
        while(n>0){
            int digit= n%10;
            rev= rev*10+digit;
            n=n/10;
        }
        return original== rev;// cannot return rev as method is boolean and rev is int
    }


    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        System.out.println("enter number");
        int n= sc.nextInt();

        if(isPalindrome(n)){
            System.out.println("palindrome");
        }
        else{
            System.out.println("not a palindrome");
        }

    }
}
