import java.sql.*;

public class BankAccountDAO {

   
    public void insertAccount(BankAccount a) {

        String query = "INSERT INTO bank_accounts VALUES(?,?,?,?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            String type;

            if (a instanceof SavingsAccount) {
                type = "Savings";
            } else if (a instanceof CurrentAccount) {
                type = "Current";
            } else {
                type = "BankAccount";
            }

            ps.setInt(1, a.getAccountId());
            ps.setString(2, a.getCustomerName());
            ps.setString(3, type);
            ps.setDouble(4, a.getBalance());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Account created successfully!");
            }

        } catch (SQLException e) {
            System.out.println("Insert Error: " + e.getMessage());
        }
    }


    public void searchAccount(int accountId) {

        String query = "SELECT * FROM bank_accounts WHERE accountId=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, accountId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    System.out.println("\nAccount Details:");
                    System.out.println("Account ID: " + rs.getInt("accountId"));
                    System.out.println("Customer Name: " + rs.getString("customerName"));
                    System.out.println("Account Type: " + rs.getString("accountType"));
                    System.out.println("Balance: " + rs.getDouble("balance"));

                } else {
                    System.out.println("Account not found!");
                }
            }

        } catch (SQLException e) {
            System.out.println("Search Error: " + e.getMessage());
        }
    }


    public void deposit(int accountId, double amount) {

        if (amount <= 0) {
            System.out.println("Deposit amount must be positive!");
            return;
        }

        String query = "UPDATE bank_accounts SET balance = balance + ? WHERE accountId=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setDouble(1, amount);
            ps.setInt(2, accountId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Deposit successful!");
            } else {
                System.out.println("Account not found!");
            }

        } catch (SQLException e) {
            System.out.println("Deposit Error: " + e.getMessage());
        }
    }


    public void withdraw(int accountId, double amount) {

        if (amount <= 0) {
            System.out.println("Withdrawal amount must be positive!");
            return;
        }

        String query = "UPDATE bank_accounts SET balance = balance - ? "
                     + "WHERE accountId=? AND balance >= ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setDouble(1, amount);
            ps.setInt(2, accountId);
            ps.setDouble(3, amount);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Withdrawal successful!");
            } else {
                System.out.println("Account not found or insufficient balance!");
            }

        } catch (SQLException e) {
            System.out.println("Withdrawal Error: " + e.getMessage());
        }
    }
}