//Print N to 1 using Recursion

public class NtoOne {

    public void printNumbers(int n) {
        helper(n);
    }

    public void helper(int i) {

        if (i < 1) {
            return;
        }

        System.out.println(i);

        helper(i - 1);
    }

    public static void main(String[] args) {
        NtoOne obj = new NtoOne();
        obj.printNumbers(5);
    }
}