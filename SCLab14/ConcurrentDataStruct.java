import java.util.concurrent.CopyOnWriteArrayList;

public class ConcurrentDataStruct {
    
    static class WriterThread extends Thread {
        private CopyOnWriteArrayList<String> list;
        private int id;
        
        public WriterThread(CopyOnWriteArrayList<String> list, int id) {
            this.list = list;
            this.id = id;
        }
        
        public void run() {
            System.out.println("Writer Thread " + id + " started");
            for (int i = 0; i < 2; i++) {
                list.add("Item-" + id + "-" + i);
                System.out.println("Writer " + id + " added: Item-" + id + "-" + i);
            }
            System.out.println("Writer Thread " + id + " finished");
        }
    }
    
    static class ReaderThread extends Thread {
        private CopyOnWriteArrayList<String> list;
        private int id;
        
        public ReaderThread(CopyOnWriteArrayList<String> list, int id) {
            this.list = list;
            this.id = id;
        }
        
        public void run() {
            System.out.println("Reader Thread " + id + " started");
            for (int i = 0; i < 2; i++) {
                System.out.println("Reader " + id + " list contents: " + list);
            }
            System.out.println("Reader Thread " + id + " finished");
        }
    }
    
    public static void main(String[] args) throws InterruptedException {
        CopyOnWriteArrayList<String> sharedList = new CopyOnWriteArrayList<>();
        
        // Create writer threads
        WriterThread writer1 = new WriterThread(sharedList, 1);
        WriterThread writer2 = new WriterThread(sharedList, 2);
        
        // Create reader threads
        ReaderThread reader1 = new ReaderThread(sharedList, 1);
        ReaderThread reader2 = new ReaderThread(sharedList, 2);
        
        // Start all threads
        writer1.start();
        writer2.start();
        reader1.start();
        reader2.start();
        
        // Wait for all threads to complete
        writer1.join();
        writer2.join();
        reader1.join();
        reader2.join();
        
        System.out.println("\nFinal list contents: " + sharedList);
        System.out.println("Final list size: " + sharedList.size());
    }
}
