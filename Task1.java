class BankAccount {
    String accountNumber;
    String accountHolderName;
    private double balance = 0;

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public double getBalance() {
        return balance;
    }

    void deposit(double amount) {
        balance += amount;
    }
    void withdraw(double amount) {
        balance -= amount;
    }
}
class SavingAmount extends BankAccount {
    double interestRate;

    void calculateInterest() {
        double balance = getBalance();
        interestRate = (balance * 5 *1) / 100;
        balance += interestRate;
        setBalance(balance);
    }
    public void display() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder Name: " + accountHolderName);
        System.out.println("Account: Balance: " + getBalance());
        System.out.println("Interest Rate: " + interestRate + "%");
    }
}

class Task1 {
    public static void main(String[] args) {

         SavingAmount s = new SavingAmount();
        double b = s.getBalance();

         s.deposit(1000);
         s.withdraw(450);
         s.calculateInterest();

         s.accountHolderName = "Asadullah Ishfaque";
         s.accountNumber = "0111223";
         s.interestRate = 5;

         s.display();
    }
}