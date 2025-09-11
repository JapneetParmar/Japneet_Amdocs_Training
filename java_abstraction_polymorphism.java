
abstract class BankAccount {
    protected String accountNumber;
    protected double balance;

    public BankAccount(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public abstract void deposit(double amount);
    public abstract void withdraw(double amount);
    public abstract void displayAccountInfo();

    public double getBalance() {
        return balance;
    }
}

class SavingsAccount extends BankAccount {
    private static final double MIN_BALANCE = 500;

    public SavingsAccount(String accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited " + amount + " to SavingsAccount.");
    }

    public void deposit(double amount, String note) {
        balance += amount;
        System.out.println("Deposited " + amount + " to SavingsAccount. Note: " + note);
    }

    @Override
    public void withdraw(double amount) {
        if (balance - amount < MIN_BALANCE) {
            System.out.println("Withdrawal denied! Balance cannot go below " + MIN_BALANCE);
        } else {
            balance -= amount;
            System.out.println("Withdrawn " + amount + " from SavingsAccount.");
        }
    }

    @Override
    public void displayAccountInfo() {
        System.out.println("SavingsAccount [AccountNumber=" + accountNumber + ", Balance=" + balance + "]");
    }
}

class CurrentAccount extends BankAccount {
    public CurrentAccount(String accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited " + amount + " to CurrentAccount.");
    }

    @Override
    public void withdraw(double amount) {
        if (balance >= amount) {
            balance -= amount;
            System.out.println("Withdrawn " + amount + " from CurrentAccount.");
        } else {
            System.out.println("Insufficient balance in CurrentAccount!");
        }
    }

    @Override
    public void displayAccountInfo() {
        System.out.println("CurrentAccount [AccountNumber=" + accountNumber + ", Balance=" + balance + "]");
    }
}

public class BankingSystem {
    
    public static void printAccountDetails(BankAccount account) {
        account.displayAccountInfo();
    }

    public static void main(String[] args) {

        SavingsAccount sa = new SavingsAccount("SA1001", 1000);
        sa.deposit(500);
        sa.deposit(200, "Salary credit");
        sa.withdraw(300);
        sa.withdraw(900); 

        CurrentAccount ca = new CurrentAccount("CA2001", 2000);
        ca.deposit(1000);
        ca.withdraw(2500); 
        ca.withdraw(1500);

        System.out.println("\n--- Polymorphism Demonstration ---");
        printAccountDetails(sa); 
        printAccountDetails(ca); 
    }
}
