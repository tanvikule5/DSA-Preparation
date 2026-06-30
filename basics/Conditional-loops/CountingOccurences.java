import java.util.Scanner;
public class CountingOccurences {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.println("enter number:");
        int input= sc.nextInt();
        System.out.println("enter digit you want to count occurences :");
        int n= sc.nextInt();
        int count=0;
        int temp=input;//keepp original value intact
        while(temp>0) {

            int rem = temp % 10;
            if (rem == n) { //compare with the digit
                count++;
            }
            temp= temp/10;
        }
        System.out.println(count);
    }
}
