import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Transaction {
    private final String id;
    private String type;
    private double amount;
    private String description;
    private String date;

    Transaction(String id, String type, double amount, String description, String date) {
        if (id == null || id.trim().isEmpty()){
            throw new IllegalArgumentException("ID cannot be null or empty");
        }
        this.id = id;
        setType(type);
        setAmount(amount);
        setDescription(description);
        setDate(date);

    }

    public String getId() {
        return id;
    }

    public String getType() {
        return type;
    }

    public double getAmount() {
        return amount;
    }

    public String getDescription() {
        return description;
    }

    public String getDate() {
        return date;
    }

    public void setType(String type){
        if(type == null){
            throw new IllegalArgumentException("Type cannot be null.");
        }
        String upperType = type.trim().toUpperCase();
        if (!upperType.equals("INCOME") && !upperType.equals("EXPENSE")){
            throw new IllegalArgumentException("Amount must be greater than 0");
        }
        this.type = type;
    }

    public void setAmount(double amount){
        if (amount <= 0){
            throw new IllegalArgumentException("Amount must me greater than 0.");
        }
        this.amount = amount;
    }

    public void setDescription(String description){
        if(description == null || description.trim().isEmpty()){
            this.description = "No description";
        } else {
            this.description = description.trim();
        }
    }

    public void setDate(String date){
        if (date == null || date.trim().isEmpty()){
            this.date = "Unknown";
        } else {
            this.date = date.trim();
        }
    }

    @Override
    public String toString(){
        return String.format("%-10s | %-7s | %10.2f | %-15s | %s",
                id, type, amount, description, date);
    }
}

public class FinanceTrackerApp {

    private static final Scanner scanner = new Scanner(System.in);
    private static final List<Transaction> transactions = new ArrayList<>();

    public static void main(String[] args) {
        while(true){
            printMenu();
            int choice = readInt("Enter your choice: ");
            System.out.println();

            switch(choice){
                case 1:
                    addTransaction();
                    break;

                case 2:
                    viewAllTransactions();
                    break;
                case 3:
                    updateTransaction();
                    break;
                case 4:
                    deleteTransaction();
                    break;
                case 5:
                    calculateBalance();
                    break;
                case 6:
                    System.out.println("Exiting application. Goobye!");
                    return;
                default:
                    System.out.println("Invalid choice. Please enter a number between 1 and 6.");
            }
        }
    }

    private static void printMenu(){
        System.out.println("==== Personal Finance Tracker ====");
        System.out.println("1. Add Transaction (Create)");
        System.out.println("2. View All Transactions (Read)");
        System.out.println("3. Update Transaction (Update)");
        System.out.println("4. Delete Transaction (Delete)");
        System.out.println("5. Calculate Balance");
        System.out.println("6. Exit");
        System.out.println("==================================");
    }

    private static int readInt(String message){
        while(true){
            System.out.print(message);
            String input = scanner.nextLine();
            try{
                return Integer.parseInt(input.trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Please enter an integer.");
            }
        }
    }

    private static Transaction findTransactionById(String id){
        for(Transaction t: transactions){
            if (t.getId().equals(id)){
                return t;
            }
        }
        return null;
    }

    private static String readType(){
        while(true){
            System.out.println("Enter type (INCOME/EXPENSE)");
            String type = scanner.nextLine().trim().toUpperCase();
            if (type.equals("INCOME")  || type.equals("EXPENSE")){
                return type;
            }
            System.out.println("Invalid type. Type must be INCOME or EXPENSE.");
        }
    }

    private static double readPositiveDouble (String message){
        while(true){
            System.out.print(message);
            String input = scanner.nextLine();
            try{
                double value = Double.parseDouble(input.trim());
                if(value <= 0){
                    System.out.println("Amount must be greater than 0. Please try again.");
                } else {
                    return value;
                }
            } catch (NumberFormatException e){
                System.out.println("Invalid number. Please enter a valid amount.");
            }
        }
    }

    private static void addTransaction(){
        System.out.println("--- Add Transaction ---");
        String id;
        while(true){
            System.out.println("Enter ID (unique): ");
            id = scanner.nextLine().trim();
            if(id.isEmpty()){
                System.out.println("ID cannot be empty. Please try again.");
                continue;
            }
            if(findTransactionById(id) != null){
                System.out.println("ID cannot be empty. Please try again.");
            } else {
                break;
            }
        }

        String type = readType();
        double amount = readPositiveDouble("Enter amount (>0): ");
        System.out.print("Enter description: ");
        String description = scanner.nextLine();
        System.out.print("Enter date (YYYY-MM-DD): ");
        String date = scanner.nextLine();

        try{
            Transaction t = new Transaction(id,type,amount,description,date);
            transactions.add(t);
            System.out.println("Transaction added successfully");
        } catch(IllegalArgumentException e) {
            System.out.println("Failed to add transaction: " + e.getMessage());
        }
    }

    private static void viewAllTransactions(){
        System.out.printf("","---View All Transaction---");

        if(transactions.isEmpty()){
            System.out.println("No transactions found.");
            return;
        }

        System.out.printf("%-10s | %-7s | %10s | %-15s | %s%n",
                "ID","TYPE","AMOUNT","DESCRIPTION","DATE" );
        System.out.println("---------------------------------------------------------------");
        for (Transaction t : transactions){
            System.out.println(t.toString());
        }
        System.out.println();
    }

    private static void updateTransaction(){
        System.out.println("---Update Transaction---");
        System.out.println("Enter ID of transaction to update: ");
        String id = scanner.nextLine().trim();

        Transaction t = findTransactionById(id);
        if(t == null){
            System.out.println("Transaction not found with ID: " + id);
            return;
        }

        System.out.println("Current transaction: ");
        System.out.println(t.toString());
        System.out.println("Leave input empty to keep current value.");

        while (true){
            System.out.print("Enter new type (INCOME/EXPENSE) or press Enter to keep [" + t.getType() + "]:");
            String input = scanner.nextLine().trim();
            if(input.isEmpty()){
                break;
            }
            try{
                t.setType(input);
                break;
            } catch (IllegalArgumentException e){
                System.out.println("Invalid type: " + e.getMessage());
            }

        }

        while(true){
            System.out.print("Enter new amount (> 0) or press Enter to keep [" + t.getAmount() + "]: ");
            String input = scanner.nextLine().trim();
            if (input.isEmpty()){
                break;
            }
            try{
                double newAmount = Double.parseDouble(input);
                t.setAmount(newAmount);
                break;
            } catch(NumberFormatException e){
                System.out.println("Invalid number. Please enter a valid amount.");
            } catch (IllegalArgumentException e){
                System.out.println("Invalid amount: " + e.getMessage());
            }
        }

        System.out.println("Enter new description or press Enter to keep [" + t.getDescription() + "]: ");
        String newDes = scanner.nextLine().trim();
        if(!newDes.isEmpty()){
            t.setDescription(newDes);
        }

        System.out.println("Enter new date (YYYY-MM-DD) or press Enter to keep [" + t.getDate() + "]: ");
        String newDate = scanner.nextLine().trim();
        if(!newDate.isEmpty()){
            t.setDate(newDate);
        }

        System.out.println("Transaction updated successfully");
    }

    private static void deleteTransaction(){
        System.out.println("---Delete Transaction---");
        System.out.print("Enter ID of transaction to delete: ");
        String id = scanner.nextLine().trim();

        Transaction t = findTransactionById(id);
        if(t == null){
            System.out.println("Transaction not found with ID: " + id);
            return;
        }
        transactions.remove(t);
        System.out.println("Transaction deleted successfully");
    }

    private static void calculateBalance(){
        System.out.println("---Calculate Balance---");

        double totalIncome = 0.0;
        double totalExpense = 0.0;

        for (Transaction t : transactions){
            if ("INCOME".equals(t.getType())){
                totalIncome += t.getAmount();
            } else if ("EXPENSE".equals(t.getType())){
                totalExpense += t.getAmount();
            }
        }

        double balance = totalIncome - totalExpense;

        System.out.printf("Total Income: %.2f%n", totalIncome);
        System.out.printf("Total Expense: %.2f%n", totalExpense);
        System.out.printf("Current Balance (Income - Expense): %.2f%n", balance);
    }
}
