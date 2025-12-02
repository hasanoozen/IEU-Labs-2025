import java.util.Scanner;
public class Q1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = input.nextLine();

        System.out.print("Enter your age: ");
        int age = input.nextInt();

        // age always 2 digits
        System.out.printf("Hello %s, you are %02d years old.%n", name, age);

        // increment age by 1
        age++;
        System.out.printf("Next year you will be %02d years old.%n", age);
    }
}
