/*Given two integers low and high, return the sum of all integers from low to high inclusive.
Example 1
Input: low = 1, high = 5
Output: 15
Explanation: 1 + 2 + 3 + 4 + 5 = 15*/
import java.util.Scanner;
class Forloop{
    public int forLoop(int low, int high){
        int sum=0;
        for(int i =low; i<=high; i++){
            sum +=i;
        }
          return sum;
    }

    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
       System.out.println("enter the first number:");
        int low =sc.nextInt();
        System.out.println("enter the second number:");
        int high =sc.nextInt();


        // when the method is non-static you cannot directly call the method
        Forloop obj = new Forloop();
        int ans = obj.forLoop(low,high);
        System.out.println(ans);
       
    }
   
}