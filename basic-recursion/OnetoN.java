//print 1 to N recursion
import java.util.Scanner;
public class OnetoN {

public static void recursion(int n,int i){
    //base case
    if(i>n){
        return;
    }
    System.out.println(i);
    recursion(i+1,n);
    }

    public static void main(String[] args){
        

        Scanner sc = new Scanner(System.in);
        System.out.print("enter how many number you want to print:");
        int n= sc.nextInt();
        

        recursion(1,n);
        sc.close();
    }
}
/* 1 to N
helper(i - 1);
System.out.println(i);