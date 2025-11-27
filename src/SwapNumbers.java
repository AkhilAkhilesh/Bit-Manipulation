import java.util.Scanner;

public class SwapNumbers {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        //Swapping 2 numbers using bitop
        long num = s.nextInt();
        long num2 = s.nextInt();
        System.out.println("Before Swapping " + num + " " + num2);

        num = num ^ num2;
        num2 = num ^ num2;
        num = num ^ num2;
        System.out.println("After Swapping " + num + " " + num2);
    }
}
