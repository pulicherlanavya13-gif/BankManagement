public class Main {

    public static void main(String[] args) {

        BankAccountDAO dao = new BankAccountDAO();

        SavingsAccount s1 = new SavingsAccount(
                101, "Navya", 10000);

        CurrentAccount c1 = new CurrentAccount(
                102, "Rahul", 20000);

        dao.insertAccount(s1);
        dao.insertAccount(c1);

        dao.searchAccount(101);

        dao.deposit(101, 2000);

        dao.withdraw(101, 1000);
        System.out.println("\nAfter Transactions:");

        dao.searchAccount(101);

        System.out.println("\nInterest Calculation:");

        System.out.println("Savings Interest: " + s1.calculateInterest());
        System.out.println("Current Interest: " + c1.calculateInterest());
    }
}