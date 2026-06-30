import java.util.Scanner;
public class CurrencyintoDollars {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("input currency in rupees:");
        int currency= sc.nextInt();

        double crd= (currency/92.67);
        System.out.println("rupees in dollars conversion:"+crd);
    }
}
