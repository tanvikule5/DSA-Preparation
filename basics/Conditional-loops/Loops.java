
package com.tanvi;
import java.util.Scanner;
public class Loops {
    public static void main(String args[]){
        /*
        for loop syntax:

        for(initialisation; condition; increment/decrement){
          //body
        }
        */

        // Q. to print numbers from 1 to 5

        /*for(int num = 1; num <= 5; num += 2 ){
            System.out.println(num);
        }
*/
        //print numbers from 1 to n
/*
        Scanner sc= new Scanner(System.in);
        int n= sc.nextInt();
        for(int num=1; num<=n; num++){
            System.out.println(num + " ");
        }
*/

        /*while loop
        Syntax:
               while(condition){
                //body
                }
        */

       /* int num = 1;
        while(num<=5){
            System.out.println(num);
                num+=1; // adds number until 5
        }
*/

        /*do while loop
           Syntax:

            do{
                // code
                }while(condition)
         */

            int n= 1;
            do {
                //System.out.println(n);
                System.out.println("hello world");
                //n++;
                //}while(n <= 5);
            }while(n!=1);
    }
}
// run while loop when you don't know the number of iterations
// run for loop when the iterations are known
// do while loop: loop will execute atleast once ,
        // because first it executes do part and then checks the condition
        // best to use when we havev to run only one statement