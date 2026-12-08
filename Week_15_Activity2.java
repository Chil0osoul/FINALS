import java.util.ArrayList;
import java.util.Scanner;

public class Week_15_Activity2 {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n=== WEEK 15 - F ACTIVITY 2 - OOP ===");
            System.out.println("1  - Animal Sound Simulator");
            System.out.println("2  - Area Calculator");
            System.out.println("3  - Employee Pay Calculator");
            System.out.println("4  - Delivery Fee Calculator");
            System.out.println("5  - Student Grade Calculator");
            System.out.println("6  - Vehicle Rental Billing System");
            System.out.println("7  - Bank Account Withdrawal Simulator");
            System.out.println("8  - Library Late Fee System");
            System.out.println("9  - Online Store Checkout System");
            System.out.println("10 - Campus Utility Billing System");
            System.out.println("0  - Exit");
            System.out.print("Choose a program: ");
            String choice = sc.nextLine().trim();
            System.out.println();
            switch (choice) {
                case "1": program1(); break;
                case "2": program2(); break;
                case "3": program3(); break;
                case "4": program4(); break;
                case "5": program5(); break;
                case "6": program6(); break;
                case "7": program7(); break;
                case "8": program8(); break;
                case "9": program9(); break;
                case "10": program10(); break;
                case "0": return;
                default: System.out.println("Invalid choice.");
            }
        }
    }

    // ----- Program 1: Animal Sound Simulator -----
    static void program1() {
        Animal a1 = new Dog(readText("Enter the dog's name: "));
        Animal a2 = new Cat(readText("Enter the cat's name: "));
        System.out.println();
        System.out.println(a1.getName() + ": " + a1.makeSound());
        System.out.println(a2.getName() + ": " + a2.makeSound());
    }

    // ----- Program 2: Area Calculator -----
    static void program2() {
        double length = readPositive("Enter rectangle length: ");
        double width = readPositive("Enter rectangle width: ");
        double radius = readPositive("Enter circle radius: ");

        Shape s1 = new Rectangle("Rectangle (" + fmt(length) + " × " + fmt(width) + ")", length, width);
        Shape s2 = new Circle("Circle (radius " + fmt(radius) + ")", radius);
        System.out.println();
        System.out.printf("%s: %.2f%n", s1.getName(), s1.calculateArea());
        System.out.printf("%s: %.2f%n", s2.getName(), s2.calculateArea());
    }

    // ----- Program 3: Employee Pay Calculator -----
    static void program3() {
        System.out.println("Salaried employee");
        String id1 = readText("  Employee ID: ");
        String name1 = readText("  Name: ");
        double fixedPay = readNonNegative("  Fixed pay (PHP): ");

        System.out.println("Hourly employee");
        String id2 = readText("  Employee ID: ");
        String name2 = readText("  Name: ");
        double hours = readNonNegative("  Hours worked: ");
        double rate = readNonNegative("  Hourly rate (PHP): ");

        Employee[] employees = {
            new SalariedEmployee(id1, name1, fixedPay),
            new HourlyEmployee(id2, name2, hours, rate)
        };
        System.out.println();
        for (Employee e : employees) {
            System.out.printf("%s | %s | PHP %,.2f%s%n",
                e.getEmployeeId(), e.getName(), e.calculatePay(), e.getDetails());
        }
    }

    // ----- Program 4: Delivery Fee Calculator -----
    static void program4() {
        System.out.println("Standard delivery");
        String track1 = readText("  Tracking number: ");
        double base1 = readNonNegative("  Base fee (PHP): ");

        System.out.println("Express delivery");
        String track2 = readText("  Tracking number: ");
        double base2 = readNonNegative("  Base fee (PHP): ");
        double surcharge = readNonNegative("  Express surcharge (PHP): ");

        Delivery[] deliveries = {
            new StandardDelivery(track1, base1),
            new ExpressDelivery(track2, base2, surcharge)
        };
        System.out.println();
        for (Delivery d : deliveries) {
            System.out.printf("%s | %s | PHP %,.2f%s%n",
                d.getTrackingNumber(), d.getType(), d.calculateFee(), d.getDetails());
        }
    }

    // ----- Program 5: Student Grade Calculator -----
    static void program5() {
        System.out.println("Lecture student");
        String id1 = readText("  Student ID: ");
        String name1 = readText("  Name: ");
        double quiz = readNumber("  Quiz score (0-100): ", 0, 100);
        double exam = readNumber("  Exam score (0-100): ", 0, 100);

        System.out.println("Lab student");
        String id2 = readText("  Student ID: ");
        String name2 = readText("  Name: ");
        double activity = readNumber("  Activity score (0-100): ", 0, 100);
        double practical = readNumber("  Practical score (0-100): ", 0, 100);

        Student[] students = {
            new LectureStudent(id1, name1, quiz, exam),
            new LabStudent(id2, name2, activity, practical)
        };
        System.out.println();
        for (Student s : students) {
            System.out.printf("%s | %s | %.2f%s%n",
                s.getStudentId(), s.getName(), s.calculateGrade(), s.getDetails());
        }
    }

    // ----- Program 6: Vehicle Rental Billing System -----
    static void program6() {
        System.out.println("Car");
        String plate1 = readText("  Plate number: ");
        int days1 = readInt("  Rental days: ", 1, Integer.MAX_VALUE);

        System.out.println("Motorcycle");
        String plate2 = readText("  Plate number: ");
        int days2 = readInt("  Rental days: ", 1, Integer.MAX_VALUE);

        System.out.println("Van");
        String plate3 = readText("  Plate number: ");
        int days3 = readInt("  Rental days: ", 1, Integer.MAX_VALUE);

        RentalVehicle[] vehicles = {
            new Car(plate1, days1),
            new Motorcycle(plate2, days2),
            new Van(plate3, days3)
        };
        System.out.println();
        double total = 0;
        for (RentalVehicle v : vehicles) {
            double cost = v.calculateRentalCost();
            System.out.printf("%s %s (%d days): PHP %,.2f%n",
                v.getClass().getSimpleName(), v.getPlateNumber(), v.getRentalDays(), cost);
            total += cost;
        }
        System.out.printf("Combined total: PHP %,.2f%n", total);
    }

    // ----- Program 7: Bank Account Withdrawal Simulator -----
    static void program7() {
        double opening = readNonNegative("Opening balance for both accounts (PHP): ");
        double first = readNumber("First withdrawal amount (PHP): ", -Double.MAX_VALUE, Double.MAX_VALUE);
        double second = readNumber("Second withdrawal amount (PHP): ", -Double.MAX_VALUE, Double.MAX_VALUE);

        BankAccount[] accounts = {
            new SavingsAccount("SA-001", opening),
            new CheckingAccount("CA-001", opening)
        };
        String[] labels = {"Savings", "Checking"};
        System.out.println();
        for (int i = 0; i < accounts.length; i++) {
            BankAccount acc = accounts[i];
            boolean ok1 = acc.withdraw(first);
            double afterFirst = acc.getBalance();
            boolean ok2 = acc.withdraw(second);
            System.out.printf("%s: PHP %,.2f after the first attempt%s | PHP %,.2f after the second%s%n",
                labels[i], afterFirst, ok1 ? "" : " (rejected)", acc.getBalance(), ok2 ? "" : " (rejected)");
        }
    }

    // ----- Program 8: Library Late Fee System -----
    static void program8() {
        ArrayList<LibraryItem> items = new ArrayList<>();
        while (true) {
            int type = readInt("Add item (1 Book, 2 Magazine, 3 DVD, 0 to finish): ", 0, 3);
            if (type == 0) {
                break;
            }
            String id = readText("  Item ID: ");
            String title = readText("  Title: ");
            int days = readInt("  Days overdue: ", 0, Integer.MAX_VALUE);
            if (type == 1) {
                items.add(new Book(id, title, days));
            } else if (type == 2) {
                items.add(new Magazine(id, title, days));
            } else {
                items.add(new DVD(id, title, days));
            }
        }

        System.out.println();
        double total = 0;
        int withFee = 0;
        for (LibraryItem item : items) {
            double fee = item.calculateLateFee();
            System.out.printf("%s (%d days): PHP %,.2f%n",
                item.getClass().getSimpleName(), item.getDaysOverdue(), fee);
            total += fee;
            if (fee > 0) {
                withFee++;
            }
        }
        System.out.printf("Total: PHP %,.2f across %d items%n", total, withFee);
    }

    // ----- Program 9: Online Store Checkout System -----
    static void program9() {
        ArrayList<Product> cart = new ArrayList<>();
        while (true) {
            int type = readInt("Add product (1 Regular, 2 Discounted, 3 Bundle, 0 to checkout): ", 0, 3);
            if (type == 0) {
                break;
            }
            String name = readText("  Name: ");
            double price = readNonNegative("  Unit price (PHP): ");
            int qty = readInt("  Quantity: ", 1, Integer.MAX_VALUE);
            if (type == 1) {
                cart.add(new RegularProduct(name, price, qty));
            } else if (type == 2) {
                double percent = readNumber("  Discount percent (0-100): ", 0, 100);
                cart.add(new DiscountedProduct(name, price, qty, percent));
            } else {
                cart.add(new BundleProduct(name, price, qty));
            }
        }

        System.out.println();
        double grandTotal = 0;
        for (Product p : cart) {
            double subtotal = p.calculateSubtotal();
            System.out.printf("%s (%d × PHP %s%s): PHP %,.2f%n",
                p.getName(), p.getQuantity(), fmt(p.getUnitPrice()), p.getDetails(), subtotal);
            grandTotal += subtotal;
        }
        System.out.printf("Grand total: PHP %,.2f%n", grandTotal);
    }

    // ----- Program 10: Campus Utility Billing System -----
    static void program10() {
        String holder = readText("Account holder: ");
        double kwh = readNonNegative("Electricity usage (kWh): ");
        double water = readNonNegative("Water usage (m³): ");
        double gb = readNonNegative("Internet usage (GB): ");

        UtilityAccount[] accounts = {
            new ElectricityAccount("U001", holder, kwh),
            new WaterAccount("U002", holder, water),
            new InternetAccount("U003", holder, gb)
        };
        System.out.println();
        UtilityAccount highest = accounts[0];
        for (UtilityAccount a : accounts) {
            System.out.printf("%s (%s): PHP %,.2f%n", a.getType(), a.getUsage(), a.calculateBill());
            if (a.calculateBill() > highest.calculateBill()) {
                highest = a;
            }
        }
        System.out.printf("Highest bill: %s, PHP %,.2f%n", highest.getType(), highest.calculateBill());
    }

    // ----- input helpers shared by all programs -----
    static String readText(String prompt) {
        System.out.print(prompt);
        return sc.nextLine().trim();
    }

    static double readNumber(String prompt, double min, double max) {
        while (true) {
            System.out.print(prompt);
            try {
                double value = Double.parseDouble(sc.nextLine().trim());
                if (value >= min && value <= max) {
                    return value;
                }
            } catch (NumberFormatException e) {
            }
            System.out.println("Invalid input, try again.");
        }
    }

    static double readPositive(String prompt) {
        return readNumber(prompt, 0, Double.MAX_VALUE);
    }

    static double readNonNegative(String prompt) {
        return readNumber(prompt, 0, Double.MAX_VALUE);
    }

    static int readInt(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            try {
                int value = Integer.parseInt(sc.nextLine().trim());
                if (value >= min && value <= max) {
                    return value;
                }
            } catch (NumberFormatException e) {
            }
            System.out.println("Invalid input, try again.");
        }
    }

    // shows 5.0 as 5 and keeps decimals like 5.5
    static String fmt(double d) {
        return d == (long) d ? String.valueOf((long) d) : String.valueOf(d);
    }
}

// ---------- Program 1: Animal Sound Simulator ----------
abstract class Animal {
    private String name;

    public Animal(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract String makeSound();
}

class Dog extends Animal {
    public Dog(String name) {
        super(name);
    }

    @Override
    public String makeSound() {
        return "Bark";
    }
}

class Cat extends Animal {
    public Cat(String name) {
        super(name);
    }

    @Override
    public String makeSound() {
        return "Meow";
    }
}

// ---------- Program 2: Area Calculator ----------
abstract class Shape {
    private String name;

    public Shape(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract double calculateArea();
}

class Rectangle extends Shape {
    private double length;
    private double width;

    public Rectangle(String name, double length, double width) {
        super(name);
        this.length = length;
        this.width = width;
    }

    @Override
    public double calculateArea() {
        return length * width;
    }
}

class Circle extends Shape {
    private double radius;

    public Circle(String name, double radius) {
        super(name);
        this.radius = radius;
    }

    @Override
    public double calculateArea() {
        return Math.PI * radius * radius;
    }
}

// ---------- Program 3: Employee Pay Calculator ----------
abstract class Employee {
    private String employeeId;
    private String name;

    public Employee(String employeeId, String name) {
        this.employeeId = employeeId;
        this.name = name;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public String getName() {
        return name;
    }

    public String getDetails() {
        return "";
    }

    public abstract double calculatePay();
}

class SalariedEmployee extends Employee {
    private double fixedPay;

    public SalariedEmployee(String employeeId, String name, double fixedPay) {
        super(employeeId, name);
        this.fixedPay = fixedPay;
    }

    @Override
    public double calculatePay() {
        return fixedPay;
    }
}

class HourlyEmployee extends Employee {
    private double hoursWorked;
    private double hourlyRate;

    public HourlyEmployee(String employeeId, String name, double hoursWorked, double hourlyRate) {
        super(employeeId, name);
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    @Override
    public double calculatePay() {
        return hoursWorked * hourlyRate;
    }

    @Override
    public String getDetails() {
        return " (" + Week_15_Activity2.fmt(hoursWorked) + " hours at PHP " + Week_15_Activity2.fmt(hourlyRate) + " per hour)";
    }
}

// ---------- Program 4: Delivery Fee Calculator ----------
abstract class Delivery {
    private String trackingNumber;

    public Delivery(String trackingNumber) {
        this.trackingNumber = trackingNumber;
    }

    public String getTrackingNumber() {
        return trackingNumber;
    }

    public String getType() {
        return "Delivery";
    }

    public String getDetails() {
        return "";
    }

    public abstract double calculateFee();
}

class StandardDelivery extends Delivery {
    private double baseFee;

    public StandardDelivery(String trackingNumber, double baseFee) {
        super(trackingNumber);
        this.baseFee = baseFee;
    }

    @Override
    public double calculateFee() {
        return baseFee;
    }

    @Override
    public String getType() {
        return "Standard";
    }
}

class ExpressDelivery extends Delivery {
    private double baseFee;
    private double expressSurcharge;

    public ExpressDelivery(String trackingNumber, double baseFee, double expressSurcharge) {
        super(trackingNumber);
        this.baseFee = baseFee;
        this.expressSurcharge = expressSurcharge;
    }

    @Override
    public double calculateFee() {
        return baseFee + expressSurcharge;
    }

    @Override
    public String getType() {
        return "Express";
    }

    @Override
    public String getDetails() {
        return " (PHP " + Week_15_Activity2.fmt(baseFee) + " base fee plus PHP " + Week_15_Activity2.fmt(expressSurcharge) + " surcharge)";
    }
}

// ---------- Program 5: Student Grade Calculator ----------
abstract class Student {
    private String studentId;
    private String name;

    public Student(String studentId, String name) {
        this.studentId = studentId;
        this.name = name;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    public String getDetails() {
        return "";
    }

    public abstract double calculateGrade();
}

class LectureStudent extends Student {
    private double quizScore;
    private double examScore;

    public LectureStudent(String studentId, String name, double quizScore, double examScore) {
        super(studentId, name);
        this.quizScore = quizScore;
        this.examScore = examScore;
    }

    @Override
    public double calculateGrade() {
        return quizScore * 0.40 + examScore * 0.60;
    }

    @Override
    public String getDetails() {
        return " (quiz " + Week_15_Activity2.fmt(quizScore) + ", exam " + Week_15_Activity2.fmt(examScore) + ")";
    }
}

class LabStudent extends Student {
    private double activityScore;
    private double practicalScore;

    public LabStudent(String studentId, String name, double activityScore, double practicalScore) {
        super(studentId, name);
        this.activityScore = activityScore;
        this.practicalScore = practicalScore;
    }

    @Override
    public double calculateGrade() {
        return activityScore * 0.50 + practicalScore * 0.50;
    }

    @Override
    public String getDetails() {
        return " (activity " + Week_15_Activity2.fmt(activityScore) + ", practical " + Week_15_Activity2.fmt(practicalScore) + ")";
    }
}

// ---------- Program 6: Vehicle Rental Billing System ----------
abstract class RentalVehicle {
    private String plateNumber;
    private int rentalDays;

    public RentalVehicle(String plateNumber, int rentalDays) {
        this.plateNumber = plateNumber;
        setRentalDays(rentalDays);
    }

    public String getPlateNumber() {
        return plateNumber;
    }

    public int getRentalDays() {
        return rentalDays;
    }

    public void setRentalDays(int rentalDays) {
        if (rentalDays < 1) {
            throw new IllegalArgumentException("Rental period must be at least one day.");
        }
        this.rentalDays = rentalDays;
    }

    public abstract double calculateRentalCost();
}

class Car extends RentalVehicle {
    private static final double DAILY_RATE = 1500;

    public Car(String plateNumber, int rentalDays) {
        super(plateNumber, rentalDays);
    }

    @Override
    public double calculateRentalCost() {
        return DAILY_RATE * getRentalDays();
    }
}

class Motorcycle extends RentalVehicle {
    private static final double DAILY_RATE = 600;

    public Motorcycle(String plateNumber, int rentalDays) {
        super(plateNumber, rentalDays);
    }

    @Override
    public double calculateRentalCost() {
        double cost = DAILY_RATE * getRentalDays();
        if (getRentalDays() >= 3) {
            cost *= 0.90;
        }
        return cost;
    }
}

class Van extends RentalVehicle {
    private static final double DAILY_RATE = 2000;
    private static final double CLEANING_FEE = 500;

    public Van(String plateNumber, int rentalDays) {
        super(plateNumber, rentalDays);
    }

    @Override
    public double calculateRentalCost() {
        return DAILY_RATE * getRentalDays() + CLEANING_FEE;
    }
}

// ---------- Program 7: Bank Account Withdrawal Simulator ----------
abstract class BankAccount {
    private String accountNumber;
    private double balance;

    public BankAccount(String accountNumber, double balance) {
        if (balance < 0) {
            throw new IllegalArgumentException("Opening balance cannot be negative.");
        }
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit must be positive.");
        }
        balance += amount;
    }

    protected void debit(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
        }
    }

    public abstract boolean withdraw(double amount);
}

class SavingsAccount extends BankAccount {
    private static final double MIN_BALANCE = 500;

    public SavingsAccount(String accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    public boolean withdraw(double amount) {
        if (amount <= 0 || getBalance() - amount < MIN_BALANCE) {
            return false;
        }
        debit(amount);
        return true;
    }
}

class CheckingAccount extends BankAccount {
    private static final double FEE = 20;

    public CheckingAccount(String accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    public boolean withdraw(double amount) {
        if (amount <= 0 || getBalance() < amount + FEE) {
            return false;
        }
        debit(amount + FEE);
        return true;
    }
}

// ---------- Program 8: Library Late Fee System ----------
abstract class LibraryItem {
    private String itemId;
    private String title;
    private int daysOverdue;

    public LibraryItem(String itemId, String title, int daysOverdue) {
        this.itemId = itemId;
        this.title = title;
        setDaysOverdue(daysOverdue);
    }

    public String getItemId() {
        return itemId;
    }

    public String getTitle() {
        return title;
    }

    public int getDaysOverdue() {
        return daysOverdue;
    }

    public void setDaysOverdue(int daysOverdue) {
        if (daysOverdue < 0) {
            throw new IllegalArgumentException("Days overdue cannot be negative.");
        }
        this.daysOverdue = daysOverdue;
    }

    public abstract double calculateLateFee();
}

class Book extends LibraryItem {
    public Book(String itemId, String title, int daysOverdue) {
        super(itemId, title, daysOverdue);
    }

    @Override
    public double calculateLateFee() {
        return 5 * getDaysOverdue();
    }
}

class Magazine extends LibraryItem {
    public Magazine(String itemId, String title, int daysOverdue) {
        super(itemId, title, daysOverdue);
    }

    @Override
    public double calculateLateFee() {
        return Math.min(3 * getDaysOverdue(), 30);
    }
}

class DVD extends LibraryItem {
    public DVD(String itemId, String title, int daysOverdue) {
        super(itemId, title, daysOverdue);
    }

    @Override
    public double calculateLateFee() {
        return 10 * getDaysOverdue();
    }
}

// ---------- Program 9: Online Store Checkout System ----------
abstract class Product {
    private String name;
    private double unitPrice;
    private int quantity;

    public Product(String name, double unitPrice, int quantity) {
        if (unitPrice < 0) {
            throw new IllegalArgumentException("Unit price cannot be negative.");
        }
        if (quantity < 1) {
            throw new IllegalArgumentException("Quantity must be at least one.");
        }
        this.name = name;
        this.unitPrice = unitPrice;
        this.quantity = quantity;
    }

    public String getName() {
        return name;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getBaseSubtotal() {
        return unitPrice * quantity;
    }

    public String getDetails() {
        return "";
    }

    public abstract double calculateSubtotal();
}

class RegularProduct extends Product {
    public RegularProduct(String name, double unitPrice, int quantity) {
        super(name, unitPrice, quantity);
    }

    @Override
    public double calculateSubtotal() {
        return getBaseSubtotal();
    }
}

class DiscountedProduct extends Product {
    private double discountPercent;

    public DiscountedProduct(String name, double unitPrice, int quantity, double discountPercent) {
        super(name, unitPrice, quantity);
        this.discountPercent = discountPercent;
    }

    @Override
    public double calculateSubtotal() {
        return getBaseSubtotal() * (1 - discountPercent / 100);
    }

    @Override
    public String getDetails() {
        return ", " + Week_15_Activity2.fmt(discountPercent) + "% off";
    }
}

class BundleProduct extends Product {
    public BundleProduct(String name, double unitPrice, int quantity) {
        super(name, unitPrice, quantity);
    }

    @Override
    public double calculateSubtotal() {
        int paidUnits = (getQuantity() / 3) * 2 + getQuantity() % 3;
        return paidUnits * getUnitPrice();
    }
}

// ---------- Program 10: Campus Utility Billing System ----------
abstract class UtilityAccount {
    private String accountNumber;
    private String accountHolder;

    public UtilityAccount(String accountNumber, String accountHolder) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public String getType() {
        return "Utility";
    }

    public String getUsage() {
        return "";
    }

    public abstract double calculateBill();
}

class ElectricityAccount extends UtilityAccount {
    private double kwh;

    public ElectricityAccount(String accountNumber, String accountHolder, double kwh) {
        super(accountNumber, accountHolder);
        if (kwh < 0) {
            throw new IllegalArgumentException("Usage cannot be negative.");
        }
        this.kwh = kwh;
    }

    @Override
    public double calculateBill() {
        if (kwh <= 100) {
            return kwh * 10;
        }
        return 100 * 10 + (kwh - 100) * 15;
    }

    @Override
    public String getType() {
        return "Electricity";
    }

    @Override
    public String getUsage() {
        return Week_15_Activity2.fmt(kwh) + " kWh";
    }
}

class WaterAccount extends UtilityAccount {
    private double cubicMeters;

    public WaterAccount(String accountNumber, String accountHolder, double cubicMeters) {
        super(accountNumber, accountHolder);
        if (cubicMeters < 0) {
            throw new IllegalArgumentException("Usage cannot be negative.");
        }
        this.cubicMeters = cubicMeters;
    }

    @Override
    public double calculateBill() {
        if (cubicMeters <= 10) {
            return cubicMeters * 20;
        }
        return 10 * 20 + (cubicMeters - 10) * 35;
    }

    @Override
    public String getType() {
        return "Water";
    }

    @Override
    public String getUsage() {
        return Week_15_Activity2.fmt(cubicMeters) + " m³";
    }
}

class InternetAccount extends UtilityAccount {
    private double gb;

    public InternetAccount(String accountNumber, String accountHolder, double gb) {
        super(accountNumber, accountHolder);
        if (gb < 0) {
            throw new IllegalArgumentException("Usage cannot be negative.");
        }
        this.gb = gb;
    }

    @Override
    public double calculateBill() {
        double bill = 999;
        if (gb > 100) {
            bill += (gb - 100) * 10;
        }
        return bill;
    }

    @Override
    public String getType() {
        return "Internet";
    }

    @Override
    public String getUsage() {
        return Week_15_Activity2.fmt(gb) + " GB";
    }
}