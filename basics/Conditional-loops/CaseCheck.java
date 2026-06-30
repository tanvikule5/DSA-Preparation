
import java.util.Scanner;
public class CaseCheck {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
            char ch= sc.next().trim().charAt(0);
        //next: print the next word
        // .trim(): removes extra spaces before and after the word
        System.out.println(ch);

        if( ch>='a' && ch<='z' ){
            System.out.println("lowercase");
            }else{
            System.out.println("uppercase");

// BUILD IN FUNCTIONS : isLowerCase(c)
                    // isUpperCase(c)
        }
    }
}
