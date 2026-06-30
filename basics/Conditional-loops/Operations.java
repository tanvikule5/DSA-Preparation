import java.util.Scanner;
public class Operations {
    public static void main(String[]args){
        Scanner sc= new Scanner(System.in);
        System.out.println("enter the first number:");
        int n1= sc.nextInt();
        System.out.println("enter the second number:");
        int n2= sc.nextInt();

        System.out.println("enter operations(+,-,*,/) you want to perform :");
        char op = sc.next().charAt(0); // so as it performs 1 operation one at a time so charAt is declare at 0 TH index

        if(op== '+'){
            System.out.println("Addition:"+(n1+n2));
        }
        else if (op=='-') {
            System.out.println("minus:" +(n1-n2));
        }
        else if (op=='*') {
            System.out.println("multiplication:"+(n1*n2));
        }
        else if (op=='/') {
            System.out.println("division:"+(n1/n2));
        }


    }
}
