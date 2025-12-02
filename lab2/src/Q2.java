import java.util.Scanner;

public class Q2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a float value: ");
        float x = input.nextFloat();
        int y = (int) x;
        System.out.println("Original float : " + x);
        System.out.println("After casting to int: " + y);

        System.out.print("Enter an int value: ");
        int a = input.nextInt();
        float fFromInt = a;
        System.out.println("Original int : " + a);
        System.out.println("Assigned directly to float: " + fFromInt);
    }
}