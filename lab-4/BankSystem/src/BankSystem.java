import java.util.Scanner;
class Account {
    private static int nextAccNo = 1000;
    protected int accNo;
    protected String name;
    protected String accType;
    protected double balance;
    protected int lastDepositDay;
    protected int lastDepositMonth;
    protected int lastDepositYear;
    public Account(String name, String accType, double initialBalance) {
        this.accNo = nextAccNo++;
        this.name = name;
        this.accType = accType;
        this.balance = initialBalance;
        this.lastDepositDay = 0;
        this.lastDepositMonth = 0;
        this.lastDepositYear = 0;
    }
    public void checkBalance() {
        System.out.println("Account No: " + accNo + ", Name: " + name + ", Balance: Rs " + balance);
    }
    public void deposit(double amount, int day, int month, int year) {
        balance += amount;
        lastDepositDay = day;
        lastDepositMonth = month;
        lastDepositYear = year;
        System.out.println("Rs " + amount + " deposited successfully.");
        System.out.println("Updated Balance: Rs " + balance);
    }
    public void withdraw(double amount) {
        System.out.println("Withdrawal method from Account class.");
    }
}
class StandardAccount extends Account {
    public StandardAccount(String name, double initialBalance) {
        super(name, "Standard", initialBalance);
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= 100000) {
            balance -= amount;
            System.out.println("Rs " + amount + " withdrawn successfully.");
        } else if (amount <= 500000) {
            double penalty = amount * 0.0005;
            balance -= (amount + penalty);
            System.out.println("Rs " + amount + " withdrawn with penalty Rs " + penalty);
        } else {
            System.out.println("Withdrawal exceeds limit! Cannot withdraw more than Rs 5,00,000.");
        }
        System.out.println("Updated Balance: Rs " + balance);
    }
}

class PremiumAccount extends Account {
    public PremiumAccount(String name, double initialBalance) {
        super(name, "Premium", initialBalance);
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= 1000000) {
            balance -= amount;
            System.out.println("Rs " + amount + " withdrawn successfully.");
        } else {
            System.out.println("Withdrawal exceeds daily limit of Rs 10,00,000!");
        }
        System.out.println("Updated Balance: Rs " + balance);
    }
}
public class BankSystem {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        Account acc1 = new StandardAccount("ram", 200000);
        Account acc2 = new PremiumAccount("ravan", 800000);
        Account[] accounts = {acc1, acc2};

        for (Account acc : accounts) {
            System.out.println("\n--- Account Details ---");
            acc.checkBalance();

            System.out.println("Depositing Rs 50000...");
            acc.deposit(50000, 10, 1, 2026);

            System.out.println("Attempting withdrawal of Rs 150000...");
            acc.withdraw(150000);
        }

        scan.close();
    }
}