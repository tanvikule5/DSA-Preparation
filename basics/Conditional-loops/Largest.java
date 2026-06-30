package com.tanvi;
import java.util.Scanner;
public class Largest {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        //Q. input 3 nos and find the largest amongst them

        int num1= sc.nextInt();
        int num2= sc.nextInt();
        int num3=sc.nextInt();

        if(num1>num2){
            System.out.println("num1 is greater number :"+" "+num1);
        }else if(num2>num3) {
            System.out.println("num2 is greater number :" +" "+ num2);
        }else if(num3>num1){
            System.out.println("num3 is greater number : "+" "+num3);
        }else{
            System.out.println("enter the correct input");
        }
        }
    }

