import java.sql.*;
import java.util.Properties;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Scanner;

public class BankApp {
    private static String URL, USER, PASSWORD;
    private static Scanner scanner = new Scanner(System.in);

    static {
        loadConfig();
    }

    private static void loadConfig() {
        Properties properties = new Properties();
        try (FileInputStream input = new FileInputStream("dbconfig.properties")) {
            properties.load(input);
            URL = properties.getProperty("accounts.db.url");
            USER = properties.getProperty("accounts.db.user");
            PASSWORD = properties.getProperty("accounts.db.password");
        } catch (IOException e) {
            System.out.println("Error: Could not find or read file");
        }
    }

    public static void main(String[] args) {
        boolean running = true;
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD)) {
            while (running) {
                System.out.println("********** MENU **********");
                System.out.println("1. View Account Balance");
                System.out.println("2. Transfer Money (Transaction)");
                System.out.println("3. Exit");
                System.out.print("Select an option: ");
                int input = scanner.nextInt();
                switch (input) {
                    case 1: {
                        showAccountDetails(conn);
                        break;
                    }
                    case 2: {
                        performTransfer(conn);
                        break;
                    }
                    case 3: {
                        running = false;
                        System.out.println("Thank you.");
                        break;
                    }
                    default: {
                        System.out.println("Invalid choice! Please try again.");
                    }
                }
            }
        } catch (SQLException e) {
            System.out.println("Connection Error: " + e.getMessage());
        }
    }

    /**
     * Option 1: Show account details
     */
    private static void showAccountDetails(Connection conn) {
        System.out.print("Enter Account Number: ");
        int accNo = scanner.nextInt();
        String query = "SELECT name, balance FROM Accounts WHERE accountNo = ?";

        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, accNo);
            ResultSet result = ps.executeQuery();
            if (result.next()) {
                System.out.printf("Account Holder : %s \nCurrent Balance: %d\n",
                        result.getString("name"), result.getInt("balance"));
            } else {
                System.out.println("Error: Account not found!");
            }
        } catch (SQLException e) {
            System.out.println("Query Error: " + e.getMessage());
        }
    }

    /*
     * OPTION 2:Money Transfer
     */
    private static void performTransfer(Connection conn) {
        System.out.print("Enter Sender Account Number: ");
        int senderAccountNo = scanner.nextInt();
        System.out.print("Enter Receiver Account Number: ");
        int receiverAccountNo = scanner.nextInt();
            /*
             *
            Basic Validation: Same account transfer check
             */
        if (senderAccountNo == receiverAccountNo) {
            System.out.println("Error: You cannot transfer money to the same account.");
            return;
        }
        System.out.print("Enter Amount to Transfer: ");
        int amount = scanner.nextInt();
        /*
         * Amount Validation
         */
        if (amount <= 0) {
            System.out.println("Error: Amount must be a positive number.");
            return;
        }

        try {
            /*
             * Sender & Receiver Existence
             */
            if (!accountExists(conn, senderAccountNo) || !accountExists(conn, receiverAccountNo)) {
                System.out.println("Error: One or both accounts do not exist");
                return;
            }
            /*
             *Check Sender's balance
             * */
            int senderBalance = getBalance(conn, senderAccountNo);
            if (senderBalance < amount) {
                System.out.println("Error: Insufficient Balance : " + senderBalance);
                return;
            }
            conn.setAutoCommit(false);
            /*
             *Update Sender (Withdraw)
             *  */
            withdraw(conn, senderAccountNo, amount);
            /*
             *  Update Receiver (Deposit)
             *  */
            deposit(conn, receiverAccountNo, amount);

            conn.commit();
            System.out.println("Success! Transfer of " + amount + " completed successfully.");
        } catch (SQLException e) {
            System.out.println("Transaction Failed: " + e.getMessage());
            try {
                if (conn != null) conn.rollback();
            } catch (SQLException ex) {
                System.out.println("Error during rollback: " + ex.getMessage());
            }
        } finally {
            try {
                if (conn != null) {
                    conn.setAutoCommit(true);
                }
            } catch (SQLException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    /**
     * Withdraw amount from sender account
     * @param conn
     * @param accountNo
     * @param amount
     * @throws SQLException
     */
    private static void withdraw(Connection conn, int accountNo, int amount) throws SQLException {
        String withdraw = "UPDATE Accounts SET balance = balance - ? WHERE accountNo = ?";
        try (PreparedStatement psWithdraw = conn.prepareStatement(withdraw)) {
            psWithdraw.setInt(1, amount);
            psWithdraw.setInt(2, accountNo);
            psWithdraw.executeUpdate();
        }
    }

    /**
     * deposit amount to receiver account
     * @param conn
     * @param accountNo
     * @param amount
     * @throws SQLException
     */
    private static void deposit(Connection conn, int accountNo, int amount) throws SQLException {
        String deposit = "UPDATE Accounts SET balance = balance + ? WHERE accountNo = ?";
        try (PreparedStatement psDeposit = conn.prepareStatement(deposit)) {
            psDeposit.setInt(1, amount);
            psDeposit.setInt(2, accountNo);
            psDeposit.executeUpdate();
        }
    }
    /**
     * check if the given account exist
     */
    private static boolean accountExists(Connection conn, int accNo) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement("SELECT 1 FROM Accounts WHERE accountNo = ?")) {
            ps.setInt(1, accNo);
            return ps.executeQuery().next();
        }
    }

    /**
     * get the account balance
     */
    private static int getBalance(Connection conn, int accNo) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement("SELECT balance FROM Accounts WHERE accountNo = ?")) {
            ps.setInt(1, accNo);
            ResultSet rs = ps.executeQuery();
            return rs.next() ? rs.getInt("balance") : 0;
        }
    }
}

