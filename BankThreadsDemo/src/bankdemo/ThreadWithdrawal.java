package bankdemo;

 

public class ThreadWithdrawal extends Thread {

    private final Bank bank;

    private final String name;

    private final double amount;

 

    public ThreadWithdrawal(Bank bank, String name, double amount) {

        this.bank = bank;

        this.name = name;

        this.amount = amount;

    }

 

    @Override

    public void run() {

        bank.withdraw(name, amount);

    }

}