import java.util.*;

class Account {
    private String name;
    private int accNo;
    private double balance;

    public Account(String name, int accNo, double balance) {
        this.name = name;
        this.accNo = accNo;
        this.balance = balance;
    }

    public void deposit(double amount) {
        balance += amount;
        System.out.println("₹" + amount + " deposited successfully.");
    }

    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("₹" + amount + " withdrawn successfully.");
        } else {
            System.out.println("Insufficient balance!");
        }
    }

    public void checkBalance() {
        System.out.println("Current Balance: ₹" + balance);
    }

    public int getAccNo() {
        return accNo;
    }

    public String getName() {
        return name;
    }
}

public class MiniBankingSystem {
    private static HashMap<Integer, Account> accounts = new HashMap<>();
    private static Scanner sc = new Scanner(System.in);

    public static void createAccount() {
        System.out.print("Enter Name: ");
        String name = sc.next();
        System.out.print("Enter Account Number: ");
        int accNo = sc.nextInt();
        System.out.print("Enter Initial Balance: ");
        double balance = sc.nextDouble();

        accounts.put(accNo, new Account(name, accNo, balance));
        System.out.println("Account created successfully!\n");
    }

    public static void bankingMenu(Account acc) {
        while (true) {
            System.out.println("\nWelcome " + acc.getName());
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Exit Account");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter amount to deposit: ");
                    acc.deposit(sc.nextDouble());
                    break;
                case 2:
                    System.out.print("Enter amount to withdraw: ");
                    acc.withdraw(sc.nextDouble());
                    break;
                case 3:
                    acc.checkBalance();
                    break;
                case 4:
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n===== MINI BANKING SYSTEM =====");
            System.out.println("1. Create Account");
            System.out.println("2. Login to Account");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    createAccount();
                    break;
                case 2:
                    System.out.print("Enter Account Number: ");
                    int accNo = sc.nextInt();
                    if (accounts.containsKey(accNo)) {
                        bankingMenu(accounts.get(accNo));
                    } else {
                        System.out.println("Account not found!");
                    }
                    break;
                case 3:
                    System.out.println("Thank you for using Mini Banking System!");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}