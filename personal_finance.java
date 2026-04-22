import java.io.*;
import java.util.*;

public class PersonalFinanceManager {

    static String fileName = "finance_data.csv";
    static Scanner sc = new Scanner(System.in);

    // CREATE & WRITE DATA INTO CSV FILE
    public static void fileData() {
        try {
            FileWriter file = new FileWriter(fileName, true);
            BufferedWriter bw = new BufferedWriter(file);

            while (true) {
                System.out.print("Enter income: ");
                int income = sc.nextInt();

                System.out.print("Enter expense: ");
                int expenses = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter date: ");
                String date = sc.nextLine();

                System.out.print("Enter category: ");
                String category = sc.nextLine();

                bw.write(date + "," + category + "," + income + "," + expenses);
                bw.newLine();

                System.out.println("DATA ADDED SUCCESSFULLY");

                System.out.print("Enter yes to continue, otherwise no: ");
                String choice = sc.nextLine();

                if (choice.equalsIgnoreCase("no"))
                    break;
            }

            bw.close();

        } catch (Exception e) {
            System.out.println("Error writing file");
        }
    }

    // READ DATA FROM FILE
    public static void readData() {
        try {
            BufferedReader br = new BufferedReader(new FileReader(fileName));
            String line;

            System.out.println("DATE | CATEGORY | INCOME | EXPENSES");

            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }

            br.close();

        } catch (Exception e) {
            System.out.println("Error reading file");
        }
    }

    // TOTAL INCOME
    public static int totalIncome() {
        int total = 0;

        try {
            BufferedReader br = new BufferedReader(new FileReader(fileName));
            String line;

            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                total += Integer.parseInt(data[2]);
            }

            br.close();

        } catch (Exception e) {
            System.out.println("Error calculating income");
        }

        System.out.println("Total Income: " + total);
        return total;
    }

    // TOTAL EXPENSES
    public static int totalExpenses() {
        int total = 0;

        try {
            BufferedReader br = new BufferedReader(new FileReader(fileName));
            String line;

            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                total += Integer.parseInt(data[3]);
            }

            br.close();

        } catch (Exception e) {
            System.out.println("Error calculating expenses");
        }

        System.out.println("Total Expenses: " + total);
        return total;
    }

    // COMPUTE BALANCE
    public static void computeBalance() {
        int income = totalIncome();
        int expenses = totalExpenses();

        int balance = income - expenses;

        System.out.println("Balance: " + balance);
    }

    // TOP 3 EXPENSES
    public static void topExpenses() {
        try {
            BufferedReader br = new BufferedReader(new FileReader(fileName));
            String line;

            ArrayList<Integer> expensesList = new ArrayList<>();

            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                expensesList.add(Integer.parseInt(data[3]));
            }

            Collections.sort(expensesList);

            System.out.println("Top 3 Expenses:");

            for (int i = 0; i < Math.min(3, expensesList.size()); i++) {
                System.out.println(expensesList.get(i));
            }

            br.close();

        } catch (Exception e) {
            System.out.println("Error finding top expenses");
        }
    }

    // EXPENSE RATIO
    public static void expenseRatio() {

        int income = totalIncome();
        int expenses = totalExpenses();

        double ratio = ((double) expenses / income) * 100;

        System.out.println("Expense Ratio: " + ratio + "%");

        if (ratio < 50)
            System.out.println("Excellent saving habits!");
        else if (ratio <= 80)
            System.out.println("Try reducing leisure spend.");
        else
            System.out.println("High spending! Review essentials.");
    }

    // EXIT PROGRAM
    public static void exitProgram() {
        System.out.println("Thank you for using Budget Manager!");
        System.out.println("Stay financially smart");
    }

    // MAIN MENU
    public static void main(String[] args) {

        while (true) {

            System.out.println("\nPERSONAL FINANCE MANAGER");
            System.out.println("1. Enter new data");
            System.out.println("2. Read file");
            System.out.println("3. Total Income");
            System.out.println("4. Total Expenses");
            System.out.println("5. Top 3 Expenses");
            System.out.println("6. Compute Balance");
            System.out.println("7. Expense Ratio");
            System.out.println("8. Exit");

            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    fileData();
                    break;

                case 2:
                    readData();
                    break;

                case 3:
                    totalIncome();
                    break;

                case 4:
                    totalExpenses();
                    break;

                case 5:
                    topExpenses();
                    break;

                case 6:
                    computeBalance();
                    break;

                case 7:
                    expenseRatio();
                    break;

                case 8:
                    exitProgram();
                    return;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}