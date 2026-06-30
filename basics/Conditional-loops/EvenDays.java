//Kunal can go out only on even days of August.

public class EvenDays {
    public static void main(String[] args) {

        int count = 0;

        for (int day = 2; day <= 31; day += 2) {
            count++;
        }

        System.out.println("Kunal can go out on " + count + " days.");
    }
}

/*Recognition Clues:

Days of a month
Numbers from A to B
Every even number
Every odd number
Every kth number

Known start + known end + fixed step
↓
Use for loop

for(i = start; i <= end; i += step)