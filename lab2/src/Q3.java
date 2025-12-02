import java.util.Scanner;

public class Q3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter amount in kurus (e.g. 12345): ");
        int totalKurus = input.nextInt();

        int lira = totalKurus / 100;
        int kurus = totalKurus % 100;
        System.out.println("Total amount: " + lira + " TL " + kurus + " kurus");


        int eachIntKurus = totalKurus / 3;
        int eachIntLira = eachIntKurus / 100;
        int eachIntRemainKurus = eachIntKurus % 100;
        System.out.println("Each friend (integer division): "
                + eachIntLira + " TL " + eachIntRemainKurus + " kurus");


        double eachFloatTL = totalKurus / 100.0 / 3.0;
        System.out.printf("Each friend (floating-point): %.2f TL%n", eachFloatTL);


        int remainingKurus = totalKurus % 3;
        System.out.println("Remaining amount after equal split: " + remainingKurus + " kurus");
    }
}