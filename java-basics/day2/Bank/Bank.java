package Bank;

import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;

abstract class Account {
    int accNo;
    String name;
    double balance;
}

class BankAccount extends Account {

    static List<Integer> acc = new ArrayList<>();
    static HashMap<Integer, BankAccount> accDetails;

    BankAccount() {
        accDetails = new HashMap<>();
    }

    BankAccount(String name, Double init) {
        this.name = name;
        this.balance = init > 0 ? init : 0.0;

    }

  
    public void createAccount(String name, Double init) {
        BankAccount b = new BankAccount(name, init);
        int accno = acc.size() + 1;
        acc.add(accno);
        accDetails.put(accno, b);

    }

    /**
     * get amount from the user and add the deposit amount to the balance
     * 
     * @param amount
     */
    public void deposit(int accno, double amount) {
        for (int i : acc) {
            System.out.println(i);
        }
        if (acc.contains(accno)) {
            BankAccount account = accDetails.get(accno);

            if (amount > 0) {
                account.balance += amount;
                System.out.println("Deposited Rs" + amount);
            } else {
                System.out.println("Invalid deposit amount.");

            }
        } else {
            System.out.println("You dont have an account .Kindly first create account to deposit");
        }
    }

    /**
     * get amount from the user and withdraw the amount
     * 
     * @param amount
     */
    public void withdraw(int accno, double amount) {
        if (acc.contains(accno)) {
            BankAccount account = accDetails.get(accno);
            if (amount > 0 && amount <= account.balance) {
                account.balance -= amount;
                System.out.println(" Withdrew Successfully rs " + amount);
            } else {
                System.out.println("Withdraw denied:Because of insufficient amount or invalid amount");
            }
        } else {
            System.out.println("You don't have an account .Kindly first create account to deposit");
        }
    }

    public void displaySummary(int accno) {
        if (acc.contains(accno)) {
            BankAccount account = accDetails.get(accno);
            System.out.println("Account Holder Details:\nA Name:" + account.name + "\n" + "Account name\n"
                    + "Balance :Rs" + account.balance);
        } else {
            System.out.println("You dont have an account..Kindly first create account to deposit");
        }
    }

}

public class Bank {

    public static void main() {

        System.out.println("Welcome to our Bank:");

        BankAccount b = new BankAccount();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your choice (1 or 2 or 3 or 4 or 5) :\n"
                + "1.Bank account creation\n2.Deposit\n3.Withdraw\n4.Summary\n5.End");
        int choice = sc.nextInt();

        while (choice != 5) {
            sc.nextLine();

            if (choice == 1) {

                System.out.print("Enter your name:");
                String name = sc.nextLine();

                System.out.println("Enter your initial Deposit");
                double initdepo = 0;
                initdepo = sc.nextDouble();

                b.createAccount(name, initdepo);
                System.out.println("Your BankAccount is Successfully creted and your Account number is"
                        + (BankAccount.acc.size()));

            } else if (choice == 2) {
                System.out.println("For Deposit Money Enter your account number:");
                int accno = sc.nextInt();

                System.out.println("Enter the amount you need to deposit");
                double amount = sc.nextDouble();

                b.deposit(accno, amount);

            } else if (choice == 3) {
                System.out.println("For Withdraw Money Enter your account number:");
                int accno = sc.nextInt();
                System.out.println("Enter the amount you need to withdraw");
                double amount = sc.nextDouble();

                b.withdraw(accno, amount);

            } else if (choice == 4) {
                System.out.println("For Withdraw Money Enter your account number:");
                int accno = sc.nextInt();
                b.displaySummary(accno);
            } else {
                System.out.println("Enter valid choice between 1 to 4");
            }
            System.out.println("Enter your choice (1 or 2 or 3 or 4 or 5) :\n"
                    + "1.Bank account creation\n2.Deposit\n3.Withdraw\n4.Summary\n5.End");

            choice = sc.nextInt();

        }

    }
}
