import java.util.Scanner;

public class WEEK_14_Program_1 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int studentCount;
        do {
            System.out.print("Number of students (1-50): ");
            studentCount = input.nextInt();

            if (studentCount < 1 || studentCount > 50) {
                System.out.println("Enter a number from 1 to 50.");
            }
        } while (studentCount < 1 || studentCount > 50);

        int[] scores = new int[studentCount];

        for (int i = 0; i < studentCount; i++) {
            int score;
            do {
                System.out.print("Enter score for student " + (i + 1) + " (0-100): ");
                score = input.nextInt();

                if (score < 0 || score > 100) {
                    System.out.println("Invalid score. Enter a value from 0 to 100.");
                }
            } while (score < 0 || score > 100);

            scores[i] = score;
        }

        int total = 0;
        int highest = scores[0];
        int lowest = scores[0];
        int passes = 0;
        int fails = 0;

        for (int score : scores) {
            total += score;

            if (score > highest) {
                highest = score;
            }
            if (score < lowest) {
                lowest = score;
            }

            if (score >= 75) {
                passes++;
            } else {
                fails++;
            }
        }

        double average = (double) total / studentCount;

        System.out.printf("%nAverage: %.2f%n", average);
        System.out.println("Highest score: " + highest);
        System.out.println("Lowest score: " + lowest);
        System.out.println("Passing scores: " + passes);
        System.out.println("Failing scores: " + fails);

        System.out.print("Student number(s) with the highest score: ");
        boolean first = true;
        for (int i = 0; i < scores.length; i++) {
            if (scores[i] == highest) {
                if (!first) {
                    System.out.print(", ");
                }
                System.out.print(i + 1);
                first = false;
            }
        }
        System.out.println();

        input.close();
    }
}