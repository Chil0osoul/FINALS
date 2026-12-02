import java.util.Scanner;

public class WEEK_14_Program_3 {
    private static final int BRANCH_COUNT = 3;
    private static final int DAY_COUNT = 5;
    private static final int MAX_SALES = 1000000;

    public static void main(String[] args) {
        int[][] sales = new int[BRANCH_COUNT][DAY_COUNT];
        int[] branchTotals = new int[BRANCH_COUNT];
        int[] dayTotals = new int[DAY_COUNT];
        int grandTotal = 0;

        try (Scanner scanner = new Scanner(System.in)) {
            for (int branch = 0; branch < BRANCH_COUNT; branch++) {
                for (int day = 0; day < DAY_COUNT; day++) {
                    sales[branch][day] = readSales(scanner, branch, day);
                    branchTotals[branch] += sales[branch][day];
                    dayTotals[day] += sales[branch][day];
                    grandTotal += sales[branch][day];
                }
            }
        }

        System.out.println("\nBranch totals:");
        int highestBranchTotal = 0;
        for (int branch = 0; branch < BRANCH_COUNT; branch++) {
            System.out.printf("Branch %d: PHP %d%n", branch + 1, branchTotals[branch]);
            if (branchTotals[branch] > highestBranchTotal) {
                highestBranchTotal = branchTotals[branch];
            }
        }

        System.out.println("\nDay totals:");
        for (int day = 0; day < DAY_COUNT; day++) {
            System.out.printf("Day %d: PHP %d%n", day + 1, dayTotals[day]);
        }

        System.out.printf("%nGrand total: PHP %d%n", grandTotal);
        System.out.printf("Highest branch total: PHP %d%n", highestBranchTotal);
        System.out.println("Branch(es) with the highest total:");
        for (int branch = 0; branch < BRANCH_COUNT; branch++) {
            if (branchTotals[branch] == highestBranchTotal) {
                System.out.printf("Branch %d%n", branch + 1);
            }
        }
    }

    private static int readSales(Scanner scanner, int branch, int day) {
        while (true) {
            System.out.printf("Enter sales for Branch %d, Day %d (0-%d): ",
                    branch + 1, day + 1, MAX_SALES);
            if (!scanner.hasNextInt()) {
                if (!scanner.hasNext()) {
                    throw new IllegalStateException("Input ended before all sales were entered.");
                }
                System.out.println("Invalid input. Enter a whole peso amount.");
                scanner.next();
                continue;
            }

            int amount = scanner.nextInt();
            if (amount < 0 || amount > MAX_SALES) {
                System.out.printf("Invalid sales amount. Enter a value from 0 to %d.%n", MAX_SALES);
                continue;
            }
            return amount;
        }
    }
}
