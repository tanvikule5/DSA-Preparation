//Sum of N numbers
import java.util.Scanner;
public class Sum{
    static int addition(int n, Scanner sc){
        int add=0;
        
        for(int i=0; i<n; i++){
            int num= sc.nextInt();
            add+=num;
            
    }
    return add;
    }


    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("print total numbers to add:");
        int n= sc.nextInt();
        System.out.println("Enter " + n + " numbers:");
        int ans=  addition(n,sc);
        System.out.println("sum of n numbers:"+ans);

    }
}