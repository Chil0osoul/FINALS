import java.util.InputMismatchException;
import java.util.Scanner;

public class WEEK_14_Program_2 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String[] names = {"Notebook", "Pen", "Folder", "USB"};
        int[] reorder = {5, 10, 5, 2};
        int[] target = {20, 30, 20, 10};
        int[] stock = new int[4];

        inputStock(input, names, stock);

        printReport(names, stock, reorder, target);

        input.close();
    }

    public static void inputStock(Scanner input, String[] names, int[] stock) {
        for (int i = 0; i < names.length; i++) {
            int quantity = -1;

            while (quantity < 0 || quantity > 10000) {
                System.out.print(names[i] + " stock: ");

                try {
                    quantity = input.nextInt();

                    if (quantity < 0 || quantity > 10000) {
                        System.out.println("Try again! Must be between 0 and 10000.");
                    }
                } catch (InputMismatchException e) {
                    System.out.println("Try again! Please enter a whole number.");
                    input.next();
                }
            }

            stock[i] = quantity;
        }
    }

    public static void printReport(String[] names, int[] stock, int[] reorder, int[] target) {
        int totalStock = 0;
        int totalOrder = 0;

        for (int i = 0; i < names.length; i++) {
            totalStock = totalStock + stock[i];

            int SuggestOrder;

            if (stock[i] <= reorder[i]) {
                SuggestOrder = target[i] - stock[i];
                totalOrder = totalOrder + SuggestOrder;
            } else {
                SuggestOrder = 0;
            }

            System.out.println(names[i] + " \nstock = " + stock[i] + " order = " + SuggestOrder);
        }

        System.out.println("Total stock: " + totalStock);
        System.out.println("Total suggested order: " + totalOrder);
    }
}