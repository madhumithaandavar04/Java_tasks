import java.util.Scanner;
import java.util.HashMap;

public class Bank {
    static HashMap<Integer, BankAccount> accountDetails = new HashMap<>();
    /**
     * get amount from the user and add the deposit amount to the balance
     * @param accountNo
     * @param amount
     */
    public static void deposit(int accountNo, double amount) {
        if (Bank.accountDetails.containsKey(accountNo)) {
            BankAccount account = Bank.accountDetails.get(accountNo);
            if (amount > 0) {
                account.setBalance(account.getBalance() + amount);
                System.out.println("Deposited Rs" + amount);
            } else {
                System.out.println("Invalid deposit amount.");
            }
        } else {
            System.out.println("Invalid account number");
        }
    }
    public static void main() {
        System.out.println("--------Welcome to Bank Management system -----------");
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your choice (1 or 2 or 3 ) :\n"
                + "1.Bank account creation\n2.Deposit to an Account\n3.Exit");
        int choice = sc.nextInt();
        sc.nextLine();
        if (choice == 1) {
            System.out.print("Enter your name:");
            String name = sc.nextLine();
            System.out.print("Enter your initial Deposit:");
            String initialDeposit = sc.nextLine();
            double initialAmount = 0.0;
            if (!initialDeposit.isEmpty()) {
                initialAmount = Double.parseDouble(initialDeposit);
            }
            BankAccount bankAccount = new SBI(name, initialAmount);
            Bank.accountDetails.put(bankAccount.getAccountNo(), bankAccount);
            System.out.println("Your BankAccount is Successfully created and your Account number is "
                    + (bankAccount.getAccountNo()));
            boolean run = true;
            while (run) {
                System.out.println("Welcome to SBI");
                System.out.println("Enter your choice (1 or 2 or 3) :\n"
                        + "1.Deposit\n2.Withdraw\n3.Summary\n4.Exit");
                int option = sc.nextInt();
                sc.nextLine();
                if (option == 1) {
                    System.out.println("Enter the amount you need to withdraw");
                    double amount = sc.nextDouble();
                    bankAccount.deposit(amount);
                } else if (option == 2) {
                    System.out.println("Enter the amount you need to withdraw");
                    double amount = sc.nextDouble();
                    bankAccount.withdraw(amount);
                } else if (option == 3) {
                    System.out.println("For display your Account details");
                    bankAccount.displaySummary();
                } else if (option == 4) {
                    run = false;
                    System.out.println("----Thank you------");
                    return;
                } else {
                    System.out.println("Enter valid choice between 1 to 3");
                }
            }
        } else if (choice == 2) {
            System.out.println("For Deposit  Money Enter your account number:");
            int accountNo = sc.nextInt();
            System.out.println("Enter the amount you need to deposit");
            double amount = sc.nextDouble();
            Bank.deposit(accountNo, amount);
        } else if (choice == 3) {
            System.out.println("-------Thank you---------");
        } else {
            System.out.println("Invalid choice.Enter between 1 to 4");
        }
    }
}
abstract class BankAccount {
    private static int counter = 0;
    private int accountNo;
    private String name;
    private double balance;
    BankAccount(String name, Double initialAmount) {
        this.accountNo = ++counter;
        this.name = name;
        this.balance = initialAmount;
    }
    /**
     * get name
     * @return name
     */
    public String getName() {
        return this.name;
    }
    /**
     *set the name
     * @param name
     */
    public void setName(String name) {
        this.name = name;
    }
    /**
     * set the balance
     * @param balance
     */
    public void setBalance(double balance) {
        this.balance = balance;
    }
    /**
     *get the balance
     * @return balance
     */
    public double getBalance() {
        return this.balance;
    }
    /**
     *get the account no
     * @return accountno
     */
    public int getAccountNo() {
        return this.accountNo;
    }
    abstract void displaySummary();
    abstract void withdraw(double amount);
    abstract void deposit(double amount);
}
class SBI extends BankAccount {
    SBI(String name, Double initialAmount) {
        super(name, initialAmount);
    }
    /**
     *withdraw amount
     * @param amount
     */
    public void withdraw(double amount) {
        BankAccount account = Bank.accountDetails.get(this.getAccountNo());
        if (amount > 0 && amount <= account.getBalance()) {
            account.setBalance(account.getBalance() - amount);
            System.out.println(" Withdrew Successfully rs " + amount);
        } else {
            System.out.println("Withdraw denied:Because of insufficient amount or invalid amount");
        }
    }
    /**
     *deposite amount
     * @param amount
     */
    public void deposit(double amount) {
        BankAccount account = Bank.accountDetails.get(this.getAccountNo());
        if (amount > 0) {
            account.setBalance(account.getBalance() + amount);
            System.out.println("Deposited Rs" + amount);
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }
    /**
     * display the bank account details
     */
    public void displaySummary() {
        System.out.println("Account Holder Details:\n Name:" + this.getName() + "\n" + "Account no : "
                + this.getAccountNo() + "\n" + "Balance :Rs" + this.getBalance());
    }
}

