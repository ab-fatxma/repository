package bankdemo;

 

import java.util.ArrayList;

import java.util.List;

 

public class DriverMain {

    public static void main(String[] args) throws InterruptedException {

        Bank obj = new Bank(500.00);

 

        // === DUMMY RUN per assignment ===

        // 4 withdrawals of $100 and 4 deposits of $50, using a LOOP to start them

        List<Thread> threads = new ArrayList<>();

 

        threads.add(new ThreadWithdrawal(obj, "W1", 100));

        threads.add(new ThreadWithdrawal(obj, "W2", 100));

        threads.add(new ThreadWithdrawal(obj, "W3", 100));

        threads.add(new ThreadWithdrawal(obj, "W4", 100));

 

        threads.add(new ThreadDeposit(obj, "D1", 50));

        threads.add(new ThreadDeposit(obj, "D2", 50));

        threads.add(new ThreadDeposit(obj, "D3", 50));

        threads.add(new ThreadDeposit(obj, "D4", 50));

 

        // Start all threads in a loop (the requirement to "run a loop to start the threads")

        for (Thread t : threads) t.start();

        for (Thread t : threads) t.join(); // wait for all to finish

 

        System.out.println("Final Balance after dummy run: $" + obj.getBalance());

 

        // === OPTIONAL: example that "creates 5 objects" and starts them in a loop ===

        // Uncomment this block if your prof wants to SEE exactly 5 thread objects created.

        /*

        List<Thread> fiveThreads = new ArrayList<>();

        fiveThreads.add(new ThreadWithdrawal(obj, "W5", 20));

        fiveThreads.add(new ThreadDeposit(obj, "D5", 40));

        fiveThreads.add(new ThreadWithdrawal(obj, "W6", 10));

        fiveThreads.add(new ThreadDeposit(obj, "D6", 10));

        fiveThreads.add(new ThreadWithdrawal(obj, "W7", 5));

 

        for (Thread t : fiveThreads) t.start();

        for (Thread t : fiveThreads) t.join();

 

        System.out.println("Final Balance after 5-object demo: $" + obj.getBalance());

        */

    }

}