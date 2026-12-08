import java.util.Scanner;

public class WEEK_14_All_Programs {

    static Scanner input = new Scanner(System.in);

    //  MAIN MENU 

    public static void main(String[] args) {
        int again;

        do {
            System.out.println("\n===== WEEK 14 - JAVA ARRAY PROGRAMS =====");
            System.out.println(" 1. Exam Score Statistics");
            System.out.println(" 2. Store Stock Reorder Report");
            System.out.println(" 3. Branch Sales Matrix");
            System.out.println(" 4. Classroom Seat Booking");
            System.out.println(" 5. Temperature Monitoring");
            System.out.println(" 6. Shopping Cart and Checkout");
            System.out.println(" 7. Warehouse Stock Transfers");
            System.out.println(" 8. Student Performance Analyzer");
            System.out.println(" 9. Consecutive Theater Reservations");
            System.out.println("10. Weekly Inventory and Lost Sales");

            int choice = readInt("Which program do you want to run (1-10)? ", 1, 10);
            System.out.println();

            switch (choice) {
                case 1: program1(); break;
                case 2: program2(); break;
                case 3: program3(); break;
                case 4: program4(); break;
                case 5: program5(); break;
                case 6: program6(); break;
                case 7: program7(); break;
                case 8: program8(); break;
                case 9: program9(); break;
                case 10: program10(); break;
            }

            again = readInt("\nDo you want to go again? (1 = Yes, 0 = No): ", 0, 1);
        } while (again == 1);

        System.out.println("Goodbye!");
        input.close();
    }

    // Reads a whole number from min to max and asks again if invalid.
    public static int readInt(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);

            if (!input.hasNextInt()) {
                if (!input.hasNext()) {
                    throw new IllegalStateException("Input ended unexpectedly.");
                }
                System.out.println("Invalid input. Enter a whole number.");
                input.next();
                continue;
            }

            int value = input.nextInt();
            if (value < min || value > max) {
                System.out.println("Invalid. Enter a value from " + min + " to " + max + ".");
                continue;
            }
            return value;
        }
    }

    // Prints centavos as pesos, e.g. 99000 -> PHP 990.00
    public static String peso(int centavos) {
        return String.format("PHP %d.%02d", centavos / 100, centavos % 100);
    }

    //  PROGRAM 1 

    public static void program1() {
        System.out.println("--- Program 1: Exam Score Statistics ---");

        int studentCount = readInt("Number of students (1-50): ", 1, 50);
        int[] scores = new int[studentCount];

        for (int i = 0; i < studentCount; i++) {
            scores[i] = readInt("Enter score for student " + (i + 1) + " (0-100): ", 0, 100);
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
    }

    //  PROGRAM 2 

    public static void program2() {
        System.out.println("--- Program 2: Store Stock Reorder Report ---");

        String[] names = {"Notebook", "Pen", "Folder", "USB"};
        int[] reorder = {5, 10, 5, 2};
        int[] target = {20, 30, 20, 10};
        int[] stock = new int[4];

        for (int i = 0; i < names.length; i++) {
            stock[i] = readInt(names[i] + " stock (0-10000): ", 0, 10000);
        }

        int totalStock = 0;
        int totalOrder = 0;

        System.out.println();
        for (int i = 0; i < names.length; i++) {
            totalStock += stock[i];

            int suggestOrder = 0;
            String flag = "";

            if (stock[i] <= reorder[i]) {
                suggestOrder = target[i] - stock[i];
                totalOrder += suggestOrder;
                flag = " (FLAGGED)";
            }

            System.out.println(names[i] + ": stock = " + stock[i]
                    + ", order = " + suggestOrder + flag);
        }

        System.out.println("Total stock: " + totalStock);
        System.out.println("Total suggested order: " + totalOrder);
    }

    //  PROGRAM 3 

    public static void program3() {
        System.out.println("--- Program 3: Branch Sales Matrix ---");

        final int BRANCH_COUNT = 3;
        final int DAY_COUNT = 5;
        final int MAX_SALES = 1000000;

        int[][] sales = new int[BRANCH_COUNT][DAY_COUNT];
        int[] branchTotals = new int[BRANCH_COUNT];
        int[] dayTotals = new int[DAY_COUNT];
        int grandTotal = 0;

        for (int branch = 0; branch < BRANCH_COUNT; branch++) {
            for (int day = 0; day < DAY_COUNT; day++) {
                sales[branch][day] = readInt("Enter sales for Branch " + (branch + 1)
                        + ", Day " + (day + 1) + " (0-" + MAX_SALES + "): ", 0, MAX_SALES);
                branchTotals[branch] += sales[branch][day];
                dayTotals[day] += sales[branch][day];
                grandTotal += sales[branch][day];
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

    //  PROGRAM 4 

    public static void program4() {
        System.out.println("--- Program 4: Classroom Seat Booking ---");

        int[][] seats = new int[4][5]; // 0 = available, 1 = booked
        int choice;

        do {
            displaySeats(seats);

            System.out.println("\n1. Book a seat");
            System.out.println("2. Cancel a seat");
            System.out.println("3. Display seats");
            System.out.println("4. Exit");
            choice = readInt("Choice: ", 1, 4);

            if (choice == 1 || choice == 2) {
                int row = readInt("Row (1-4): ", 1, 4) - 1;
                int col = readInt("Column (1-5): ", 1, 5) - 1;

                if (choice == 1) {
                    if (seats[row][col] == 1) {
                        System.out.println("Seat is already booked.");
                    } else {
                        seats[row][col] = 1;
                        System.out.println("Seat booked.");
                    }
                } else {
                    if (seats[row][col] == 0) {
                        System.out.println("Seat is already empty.");
                    } else {
                        seats[row][col] = 0;
                        System.out.println("Booking cancelled.");
                    }
                }
            }

            System.out.println("Available seats: " + countAvailable(seats));
        } while (choice != 4);
    }

    public static void displaySeats(int[][] seats) {
        System.out.println("\nSeat matrix (0 = available, 1 = booked):");
        System.out.println("      C1 C2 C3 C4 C5");
        for (int row = 0; row < seats.length; row++) {
            System.out.print("Row " + (row + 1) + " ");
            for (int col = 0; col < seats[row].length; col++) {
                System.out.print("  " + seats[row][col]);
            }
            System.out.println();
        }
    }

    public static int countAvailable(int[][] seats) {
        int count = 0;
        for (int row = 0; row < seats.length; row++) {
            for (int col = 0; col < seats[row].length; col++) {
                if (seats[row][col] == 0) {
                    count++;
                }
            }
        }
        return count;
    }

    //  PROGRAM 5 

    public static void program5() {
        System.out.println("--- Program 5: Temperature Monitoring ---");

        int[][] temperatures = new int[3][4];

        for (int sensor = 0; sensor < 3; sensor++) {
            for (int period = 0; period < 4; period++) {
                temperatures[sensor][period] = readInt("Sensor " + (sensor + 1)
                        + ", Period " + (period + 1) + " (-20 to 60 C): ", -20, 60);
            }
        }

        System.out.println("\nAverage temperature per sensor:");
        for (int sensor = 0; sensor < 3; sensor++) {
            int sum = 0;
            for (int period = 0; period < 4; period++) {
                sum += temperatures[sensor][period];
            }
            System.out.printf("Sensor %d: %.2f C%n", sensor + 1, sum / 4.0);
        }

        System.out.println("\nReadings greater than 35 C:");
        boolean anyAlert = false;
        for (int sensor = 0; sensor < 3; sensor++) {
            for (int period = 0; period < 4; period++) {
                if (temperatures[sensor][period] > 35) {
                    System.out.println("ALERT: Sensor " + (sensor + 1) + ", Period "
                            + (period + 1) + " = " + temperatures[sensor][period] + " C");
                    anyAlert = true;
                }
            }
        }
        if (!anyAlert) {
            System.out.println("No alerts.");
        }

        int max = temperatures[0][0];
        for (int sensor = 0; sensor < 3; sensor++) {
            for (int period = 0; period < 4; period++) {
                if (temperatures[sensor][period] > max) {
                    max = temperatures[sensor][period];
                }
            }
        }

        System.out.println("\nMaximum temperature: " + max + " C");
        System.out.println("Location(s):");
        for (int sensor = 0; sensor < 3; sensor++) {
            for (int period = 0; period < 4; period++) {
                if (temperatures[sensor][period] == max) {
                    System.out.println("Sensor " + (sensor + 1) + ", Period " + (period + 1));
                }
            }
        }
    }

    //  PROGRAM 6 

    public static void program6() {
        System.out.println("--- Program 6: Shopping Cart and Checkout ---");

        String[] names = {"USB", "Notebook", "Pen", "Folder"};
        int[] prices = {350, 200, 20, 15};
        int[] stock = {10, 10, 20, 20};
        int[] cart = new int[4];

        boolean saleDone = false;

        while (!saleDone) {
            System.out.println("\n1. Add item");
            System.out.println("2. Remove item");
            System.out.println("3. View cart");
            System.out.println("4. Pay");
            System.out.println("5. Cancel");
            int choice = readInt("Choice: ", 1, 5);

            if (choice == 1) {
                showProducts(names, prices, stock);
                int item = readInt("Product number (1-4): ", 1, 4) - 1;
                int quantity = readInt("Quantity (1-1000): ", 1, 1000);

                if (cart[item] + quantity > stock[item]) {
                    System.out.println("Not enough stock. Available: " + stock[item]
                            + ", already in cart: " + cart[item]);
                } else {
                    cart[item] += quantity;
                    System.out.println("Added " + quantity + " x " + names[item]);
                }

            } else if (choice == 2) {
                int item = readInt("Product number (1-4): ", 1, 4) - 1;
                int quantity = readInt("Quantity to remove (1-1000): ", 1, 1000);

                if (quantity > cart[item]) {
                    System.out.println("Cannot remove more than the cart quantity ("
                            + cart[item] + ").");
                } else {
                    cart[item] -= quantity;
                    System.out.println("Removed " + quantity + " x " + names[item]);
                }

            } else if (choice == 3) {
                viewCart(names, prices, cart);

            } else if (choice == 4) {
                int subtotal = cartSubtotal(prices, cart);

                if (subtotal == 0) {
                    System.out.println("Cart is empty. Cannot check out.");
                } else {
                    // all money is in centavos
                    int subtotalCentavos = subtotal * 100;
                    int discountCentavos = 0;
                    if (subtotal >= 1000) {
                        // 10 percent, rounded half up to the centavo
                        discountCentavos = (subtotalCentavos * 10 + 50) / 100;
                    }
                    int totalCentavos = subtotalCentavos - discountCentavos;

                    System.out.println("Subtotal: " + peso(subtotalCentavos));
                    System.out.println("Discount: " + peso(discountCentavos));
                    System.out.println("Total due: " + peso(totalCentavos));

                    int cash = readInt("Cash payment in whole pesos (0-1000000): ", 0, 1000000);
                    int cashCentavos = cash * 100;

                    if (cashCentavos < totalCentavos) {
                        System.out.println("Insufficient payment. Nothing was changed.");
                    } else {
                        for (int i = 0; i < names.length; i++) {
                            stock[i] -= cart[i];
                        }

                        System.out.println("\n----- RECEIPT -----");
                        for (int i = 0; i < names.length; i++) {
                            if (cart[i] > 0) {
                                System.out.println(names[i] + " x " + cart[i] + " = PHP "
                                        + (cart[i] * prices[i]));
                            }
                        }
                        System.out.println("Subtotal: " + peso(subtotalCentavos));
                        System.out.println("Discount: " + peso(discountCentavos));
                        System.out.println("Total:    " + peso(totalCentavos));
                        System.out.println("Cash:     " + peso(cashCentavos));
                        System.out.println("Change:   " + peso(cashCentavos - totalCentavos));
                        System.out.println("-------------------");
                        saleDone = true;
                    }
                }

            } else {
                System.out.println("Sale cancelled. Stock unchanged.");
                saleDone = true;
            }
        }
    }

    public static void showProducts(String[] names, int[] prices, int[] stock) {
        System.out.println("\nProducts:");
        for (int i = 0; i < names.length; i++) {
            System.out.println((i + 1) + ". " + names[i] + " - PHP " + prices[i]
                    + " (stock: " + stock[i] + ")");
        }
    }

    public static int cartSubtotal(int[] prices, int[] cart) {
        int subtotal = 0;
        for (int i = 0; i < cart.length; i++) {
            subtotal += prices[i] * cart[i];
        }
        return subtotal;
    }

    public static void viewCart(String[] names, int[] prices, int[] cart) {
        System.out.println("\nCart:");
        boolean empty = true;
        for (int i = 0; i < names.length; i++) {
            if (cart[i] > 0) {
                System.out.println(names[i] + " x " + cart[i] + " = PHP " + (cart[i] * prices[i]));
                empty = false;
            }
        }
        if (empty) {
            System.out.println("(empty)");
        }
        System.out.println("Subtotal: PHP " + cartSubtotal(prices, cart));
    }

    //  PROGRAM 7 

    public static void program7() {
        System.out.println("--- Program 7: Warehouse Stock Transfers ---");

        int[][] stock = {
            {20, 30, 40, 50},
            {15, 25, 35, 45},
            {10, 20, 30, 40}
        };
        int[][] history = new int[50][4]; // source, destination, product, quantity
        int historyCount = 0;

        showStock(stock);

        int choice;
        do {
            System.out.println("\n1. Transfer");
            System.out.println("2. Display stock");
            System.out.println("3. Show history");
            System.out.println("4. Exit");
            choice = readInt("Choice: ", 1, 4);

            if (choice == 1) {
                if (historyCount >= 50) {
                    System.out.println("History is full. Transfer rejected.");
                } else {
                    int source = readInt("Source warehouse (1-3): ", 1, 3) - 1;
                    int destination = readInt("Destination warehouse (1-3): ", 1, 3) - 1;
                    int product = readInt("Product (1-4): ", 1, 4) - 1;
                    int quantity = readInt("Quantity (1-1000): ", 1, 1000);

                    if (source == destination) {
                        System.out.println("Source and destination must be different. Rejected.");
                    } else if (quantity > stock[source][product]) {
                        System.out.println("Not enough stock in the source. Rejected.");
                    } else if (stock[destination][product] + quantity > 1000) {
                        System.out.println("Destination capacity of 1000 exceeded. Rejected.");
                    } else {
                        int totalBefore = totalStock(stock);

                        stock[source][product] -= quantity;
                        stock[destination][product] += quantity;

                        history[historyCount][0] = source + 1;
                        history[historyCount][1] = destination + 1;
                        history[historyCount][2] = product + 1;
                        history[historyCount][3] = quantity;
                        historyCount++;

                        int totalAfter = totalStock(stock);

                        System.out.println("Transfer recorded.");
                        System.out.println("Warehouse " + (source + 1) + " now has "
                                + stock[source][product] + ", Warehouse " + (destination + 1)
                                + " now has " + stock[destination][product]);
                        if (totalBefore == totalAfter) {
                            System.out.println("Check passed: total stock unchanged (" + totalAfter + ").");
                        } else {
                            System.out.println("Check FAILED: total stock changed!");
                        }
                    }
                }

            } else if (choice == 2) {
                showStock(stock);

            } else if (choice == 3) {
                System.out.println("\nTransfer history (" + historyCount + "/50):");
                if (historyCount == 0) {
                    System.out.println("(no transfers yet)");
                }
                for (int i = 0; i < historyCount; i++) {
                    System.out.println((i + 1) + ". Warehouse " + history[i][0] + " -> Warehouse "
                            + history[i][1] + ", Product " + history[i][2]
                            + ", Qty " + history[i][3]);
                }
            }
        } while (choice != 4);
    }

    public static void showStock(int[][] stock) {
        System.out.println("\nStock (rows = warehouses, columns = products):");
        System.out.println("             P1   P2   P3   P4");
        for (int w = 0; w < stock.length; w++) {
            System.out.print("Warehouse " + (w + 1));
            for (int p = 0; p < stock[w].length; p++) {
                System.out.printf("%5d", stock[w][p]);
            }
            System.out.println();
        }

        System.out.print("Totals      ");
        for (int p = 0; p < stock[0].length; p++) {
            int sum = 0;
            for (int w = 0; w < stock.length; w++) {
                sum += stock[w][p];
            }
            System.out.printf("%5d", sum);
        }
        System.out.println();
    }

    public static int totalStock(int[][] stock) {
        int total = 0;
        for (int w = 0; w < stock.length; w++) {
            for (int p = 0; p < stock[w].length; p++) {
                total += stock[w][p];
            }
        }
        return total;
    }

    //  PROGRAM 8 

    public static void program8() {
        System.out.println("--- Program 8: Student Performance Analyzer ---");

        int n = readInt("Number of students (2-10): ", 2, 10);
        int[][] marks = new int[n][4];
        double[] average = new double[n];
        boolean[] qualified = new boolean[n];
        int[] order = new int[n];

        for (int s = 0; s < n; s++) {
            for (int sub = 0; sub < 4; sub++) {
                marks[s][sub] = readInt("Student " + (s + 1) + ", Subject " + (sub + 1)
                        + " (0-100): ", 0, 100);
            }
        }

        // student averages and qualification
        for (int s = 0; s < n; s++) {
            int sum = 0;
            boolean allAbove60 = true;
            for (int sub = 0; sub < 4; sub++) {
                sum += marks[s][sub];
                if (marks[s][sub] < 60) {
                    allAbove60 = false;
                }
            }
            average[s] = sum / 4.0;
            qualified[s] = average[s] >= 75 && allAbove60;
            order[s] = s;
        }

        // subject totals and lowest average
        int[] subjectTotals = new int[4];
        for (int s = 0; s < n; s++) {
            for (int sub = 0; sub < 4; sub++) {
                subjectTotals[sub] += marks[s][sub];
            }
        }
        int lowestTotal = subjectTotals[0];
        for (int sub = 1; sub < 4; sub++) {
            if (subjectTotals[sub] < lowestTotal) {
                lowestTotal = subjectTotals[sub];
            }
        }

        // insertion sort of the index array, highest average first
        for (int i = 1; i < n; i++) {
            int key = order[i];
            int j = i - 1;
            while (j >= 0 && average[order[j]] < average[key]) {
                order[j + 1] = order[j];
                j--;
            }
            order[j + 1] = key;
        }

        System.out.println("\nStudent results (original order):");
        for (int s = 0; s < n; s++) {
            System.out.printf("Student %d: average %.2f - %s%n", s + 1, average[s],
                    qualified[s] ? "Qualified" : "Not Qualified");
        }

        System.out.println("\nRanking (competition ranking):");
        int rank = 1;
        for (int pos = 0; pos < n; pos++) {
            int s = order[pos];
            if (pos > 0 && average[s] != average[order[pos - 1]]) {
                rank = pos + 1;
            }
            System.out.printf("Rank %d: Student %d (%.2f)%n", rank, s + 1, average[s]);
        }

        System.out.println("\nSubject averages:");
        for (int sub = 0; sub < 4; sub++) {
            System.out.printf("Subject %d: %.2f%n", sub + 1, (double) subjectTotals[sub] / n);
        }

        System.out.print("Subject(s) needing support (lowest average): ");
        boolean first = true;
        for (int sub = 0; sub < 4; sub++) {
            if (subjectTotals[sub] == lowestTotal) {
                if (!first) {
                    System.out.print(", ");
                }
                System.out.print("Subject " + (sub + 1));
                first = false;
            }
        }
        System.out.println();
    }

    //  PROGRAM 9 

    public static void program9() {
        System.out.println("--- Program 9: Consecutive Theater Reservations ---");

        int[][] seats = new int[5][8]; // 0 = available, otherwise booking ID
        int nextId = 1;
        int choice;

        do {
            System.out.println("\n1. Book a group");
            System.out.println("2. Cancel a booking");
            System.out.println("3. Display seats");
            System.out.println("4. Exit");
            choice = readInt("Choice: ", 1, 4);

            if (choice == 1) {
                int size = readInt("Group size (1-8): ", 1, 8);
                int foundRow = -1;
                int foundCol = -1;

                // row-first, left-to-right search for the first free block
                for (int r = 0; r < 5 && foundRow == -1; r++) {
                    for (int c = 0; c + size <= 8 && foundRow == -1; c++) {
                        boolean free = true;
                        for (int k = 0; k < size; k++) {
                            if (seats[r][c + k] != 0) {
                                free = false;
                            }
                        }
                        if (free) {
                            foundRow = r;
                            foundCol = c;
                        }
                    }
                }

                if (foundRow == -1) {
                    System.out.println("No row has " + size + " consecutive free seats. Nothing changed.");
                } else {
                    for (int k = 0; k < size; k++) {
                        seats[foundRow][foundCol + k] = nextId;
                    }
                    System.out.println("Booked ID " + nextId + ": Row " + (foundRow + 1)
                            + ", Seats " + (foundCol + 1) + " to " + (foundCol + size));
                    nextId++;
                }

            } else if (choice == 2) {
                int id = readInt("Booking ID to cancel: ", 1, 1000000);

                if (id >= nextId) {
                    System.out.println("Unknown booking ID.");
                } else {
                    int freed = 0;
                    for (int r = 0; r < 5; r++) {
                        for (int c = 0; c < 8; c++) {
                            if (seats[r][c] == id) {
                                seats[r][c] = 0;
                                freed++;
                            }
                        }
                    }
                    if (freed == 0) {
                        System.out.println("Booking ID " + id + " was already cancelled.");
                    } else {
                        System.out.println("Cancelled ID " + id + ". Seats freed: " + freed);
                    }
                }
            }

            if (choice != 4) {
                displayTheater(seats);
            }
        } while (choice != 4);
    }

    public static void displayTheater(int[][] seats) {
        System.out.println("\nSeats (0 = available, number = booking ID):");
        System.out.print("      ");
        for (int c = 0; c < 8; c++) {
            System.out.printf("%4s", "S" + (c + 1));
        }
        System.out.println();

        int available = 0;
        for (int r = 0; r < 5; r++) {
            System.out.print("Row " + (r + 1) + " ");
            for (int c = 0; c < 8; c++) {
                System.out.printf("%4d", seats[r][c]);
                if (seats[r][c] == 0) {
                    available++;
                }
            }
            System.out.println();
        }
        System.out.println("Available seats: " + available);
    }

    //  PROGRAM 10 

    public static void program10() {
        System.out.println("--- Program 10: Weekly Inventory and Lost Sales ---");

        int[][] received = new int[3][7];
        int[][] demand = new int[3][7];
        int[][] sold = new int[3][7];
        int[][] lost = new int[3][7];
        int[][] closing = new int[3][7];

        int[] stock = {10, 15, 20};
        int[] opening = {10, 15, 20};
        int[] reorder = {5, 5, 5};
        int[] price = {100, 50, 25};

        for (int day = 0; day < 7; day++) {
            System.out.println("\n-- Day " + (day + 1) + " --");
            for (int p = 0; p < 3; p++) {
                received[p][day] = readInt("Product " + (p + 1) + " delivery (0-1000): ", 0, 1000);
                demand[p][day] = readInt("Product " + (p + 1) + " demand (0-1000): ", 0, 1000);

                int available = stock[p] + received[p][day];
                if (demand[p][day] < available) {
                    sold[p][day] = demand[p][day];
                } else {
                    sold[p][day] = available;
                }
                lost[p][day] = demand[p][day] - sold[p][day];
                closing[p][day] = available - sold[p][day];
                stock[p] = closing[p][day];
            }
        }

        System.out.println("\n===== PRODUCT REPORT =====");
        for (int p = 0; p < 3; p++) {
            int unitsSold = 0;
            int lostUnits = 0;
            for (int day = 0; day < 7; day++) {
                unitsSold += sold[p][day];
                lostUnits += lost[p][day];
            }
            System.out.println("Product " + (p + 1) + ": sold = " + unitsSold
                    + ", lost = " + lostUnits + ", revenue = PHP " + (unitsSold * price[p]));
        }

        System.out.println("\n===== REVENUE PER DAY =====");
        int[] dayRevenue = new int[7];
        int highestRevenue = 0;
        for (int day = 0; day < 7; day++) {
            for (int p = 0; p < 3; p++) {
                dayRevenue[day] += sold[p][day] * price[p];
            }
            System.out.println("Day " + (day + 1) + ": PHP " + dayRevenue[day]);
            if (dayRevenue[day] > highestRevenue) {
                highestRevenue = dayRevenue[day];
            }
        }

        System.out.print("Day(s) with the highest revenue (PHP " + highestRevenue + "): ");
        boolean first = true;
        for (int day = 0; day < 7; day++) {
            if (dayRevenue[day] == highestRevenue) {
                if (!first) {
                    System.out.print(", ");
                }
                System.out.print("Day " + (day + 1));
                first = false;
            }
        }
        System.out.println();

        System.out.println("\n===== FINAL STOCK =====");
        for (int p = 0; p < 3; p++) {
            System.out.print("Product " + (p + 1) + ": " + stock[p]);
            if (stock[p] <= reorder[p]) {
                System.out.print("  ** LOW STOCK ALERT **");
            }
            System.out.println();
        }

        System.out.println("\n===== VERIFICATION =====");
        for (int p = 0; p < 3; p++) {
            int totalReceived = 0;
            int totalSold = 0;
            for (int day = 0; day < 7; day++) {
                totalReceived += received[p][day];
                totalSold += sold[p][day];
            }
            int expected = opening[p] + totalReceived - totalSold;
            if (expected == closing[p][6]) {
                System.out.println("Product " + (p + 1) + ": OK (" + opening[p] + " + "
                        + totalReceived + " - " + totalSold + " = " + expected + ")");
            } else {
                System.out.println("Product " + (p + 1) + ": MISMATCH");
            }
        }
    }
}