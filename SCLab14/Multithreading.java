public class Multithreading {
    
    static class NumberThread extends Thread {
        public void run() {
            System.out.println("NumberThread started");
            for (int i = 1; i <= 10; i++) {
                System.out.println("Number: " + i);
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
            System.out.println("NumberThread finished");
        }
    }
    
    static class SquareThread implements Runnable {
        public void run() {
            System.out.println("SquareThread started");
            for (int i = 1; i <= 10; i++) {
                System.out.println("Square: " + (i * i));
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
            System.out.println("SquareThread finished");
        }
    }
    
    public static void main(String[] args) {
        System.out.println("Main thread started");
        
        // Create thread using Thread class
        NumberThread numberThread = new NumberThread();
        
        // Create thread using Runnable interface
        Thread squareThread = new Thread(new SquareThread());
        
        // Start both threads
        numberThread.start();
        squareThread.start();
        
        System.out.println("Main thread finished");
    }
}
