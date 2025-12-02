import java.util.Scanner;

public class Q5 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter quiz 1 score: ");
        double q1 = input.nextDouble();

        System.out.print("Enter quiz 2 score: ");
        double q2 = input.nextDouble();

        System.out.print("Enter quiz 3 score: ");
        double q3 = input.nextDouble();

        System.out.print("Enter final exam score: ");
        double fin = input.nextDouble();

        double quizAverage = (q1 + q2 + q3) / 3.0;
        double finalGrade = quizAverage * 0.40 + fin * 0.60;

        System.out.printf("Quiz average: %.2f%n", quizAverage);
        System.out.printf("Final grade : %.2f%n", finalGrade);
    }
}
