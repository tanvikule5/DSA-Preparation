import java.util.Scanner;
public class CountingO2 {
    public static void main(String[] args){
        int n= 1234445;

        int count=0;

        while(n>0){
            int rem=n%10;//taking remainder
            if (rem==5){
                count++;
            }
            n=n/10;
        }
        System.out.println(count);
    }
}
