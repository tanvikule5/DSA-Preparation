package com.tanvi;
import java.util.Scanner;
public class Reverse2 {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);

        int input=sc.nextInt();

        int reverse=0;
        int temp=input;
        while(temp >0){
            int rem= temp%10;// remainder
            reverse=reverse*10+rem;
            temp=temp/10;
        }
        System.out.println(reverse);
    }
}
