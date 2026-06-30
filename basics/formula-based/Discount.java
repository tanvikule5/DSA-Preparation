import java.util.Scanner;
public class Discount{

    static double calculate(double originalprice, double discountperc){

        double discountamount=(originalprice * discountperc)/100;
        double finalprice= originalprice-discountamount;
        return finalprice;
        
}
        

    // discount amount : (Original price * Discount% ) /100
    // final price : Original price- Discount Amount 
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        System.out.print("enter original price:");
        double originalprice= sc.nextDouble();

        System.out.print("enter discount percentage:");
        double discountperc=sc.nextDouble();

    
        double price= calculate(originalprice, discountperc);
System.out.print("final price:"+price);
    }
}