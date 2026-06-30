

public class Conditionals {
    public static void main(String args[]){
        /*
        Syntax of if statements:
        if(boolean expression T OR F){
                //body
           } else{
                //do this
                }
         */
        int salary= 25000;
        /*if(salary > 1000){
            salary += 100;
        }else{
            salary +=200;
        }
        System.out.println(salary); //prints the result after decision making is complete
    } //you can also use print statement inside the conditional statements but you have to write it twice
    //so instead it written after the decision making is done for better clairy of code
*/



        if(salary > 30000){
            salary+=100;
        } else if (salary> 5000) {
            salary+=300;
        }
        else{
            System.out.println("enter right value");
        }
        System.out.println(salary);

        }

    }


