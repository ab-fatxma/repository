package bankdemo;

 

public class Bank {

    private double balance;

 

    public Bank(double balance) {

        this.balance = balance;

        System.out.println("Opening Bank with $" + balance);

    }

 

    public synchronized void withdraw(String name, double amount) {

        if (balance >= amount) {

            System.out.println(name + " withdrawing $" + amount);

            balance -= amount;

            System.out.println("Balance after withdrawal: $" + balance);

        } else {

            System.out.println(name + " tried to withdraw $" + amount + " but INSUFFICIENT FUNDS. Balance: $" + balance);

        }

        try { Thread.sleep(50); } catch (InterruptedException ignored) {}

    }

 

    public synchronized void deposit(String name, double amount) {

        System.out.println(name + " depositing $" + amount);

        balance += amount;

        System.out.println("Balance after deposit: $" + balance);

        try { Thread.sleep(50); } catch (InterruptedException ignored) {}

    }

 

    public synchronized double getBalance() {

        return balance;

    }

}