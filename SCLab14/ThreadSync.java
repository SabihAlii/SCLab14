public class ThreadSync {
    
    static class Counter {
        private int count = 0;
        
        // Synchronized method to ensure thread safety
        public synchronized void increment() {
            count++;
        }
        
        public synchronized int getCount() {
            return count;
        }
    }
    
    static class IncrementThread extends Thread {
        private Counter counter;
        private int id;
        
        public IncrementThread(Counter counter, int id) {
            this.counter = counter;
            this.id = id;
        }
        
        public void run() {
            System.out.println("Thread " + id + " started");
            for (int i = 0; i < 100; i++) {
                counter.increment();
            }
            System.out.println("Thread " + id + " finished");
        }
    }
    
    public static void main(String[] args) throws InterruptedException {
        Counter counter = new Counter();
        
        // Create and start three threads
        Thread thread1 = new IncrementThread(counter, 1);
        Thread thread2 = new IncrementThread(counter, 2);
        Thread thread3 = new IncrementThread(counter, 3);
        
        thread1.start();
        thread2.start();
        thread3.start();
        
        // Wait for all threads to complete
        thread1.join();
        thread2.join();
        thread3.join();
        
        System.out.println("Final counter value: " + counter.getCount());
    }
}
