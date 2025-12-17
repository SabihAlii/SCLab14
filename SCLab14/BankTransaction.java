import java.util.Random;

public class BankTransaction {
    
    static class BankAccount {
        private double balance = 0;
        
        public synchronized void deposit(double amount) {
            double oldBalance = balance;
            balance += amount;
            System.out.println(Thread.currentThread().getName() + " deposited: $" + amount 
                + " | Balance: $" + oldBalance + " -> $" + balance);
        }
        
        public synchronized void withdraw(double amount) {
            double oldBalance = balance;
            balance -= amount;
            System.out.println(Thread.currentThread().getName() + " withdrew: $" + amount 
                + " | Balance: $" + oldBalance + " -> $" + balance);
        }
        
        public synchronized double getBalance() {
            return balance;
        }
    }
    
    static class ClientThread extends Thread {
        private BankAccount account;
        private Random random;
        
        public ClientThread(BankAccount account, String name) {
            super(name);
            this.account = account;
            this.random = new Random();
        }
        
        public void run() {
            for (int i = 0; i < 3; i++) {
                if (random.nextBoolean()) {
                    account.deposit(random.nextDouble() * 100);
                } else {
                    account.withdraw(random.nextDouble() * 50);
                }
                try {
                    Thread.sleep(50);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
    }
    
    public static void main(String[] args) throws InterruptedException {
        BankAccount account = new BankAccount();
        
        System.out.println("=== Bank Transaction System ===");
        System.out.println("Initial Balance: $" + account.getBalance() + "\n");
        
        // Create client threads
        Thread client1 = new ClientThread(account, "Client-1");
        Thread client2 = new ClientThread(account, "Client-2");
        Thread client3 = new ClientThread(account, "Client-3");
        
        // Start all clients
        client1.start();
        client2.start();
        client3.start();
        
        // Wait for all clients to finish
        client1.join();
        client2.join();
        client3.join();
        
        System.out.println("\n=== Final Results ===");
        System.out.println("Final Balance: $" + String.format("%.2f", account.getBalance()));
    }
}
