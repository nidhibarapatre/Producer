import java.util.LinkedList;
import java.util.Queue;

public class SharedQueue {

    private Queue<Integer> queue = new LinkedList<>();
    private int capacity;

    public SharedQueue(int capacity) {
        this.capacity = capacity;
    }

    // Producer adds item
    public synchronized void produce(int item) throws InterruptedException {

        while (queue.size() == capacity) {
            System.out.println("Queue full. Producer waiting...");
            wait(); // wait until consumer consumes
        }

        queue.add(item);
        System.out.println("Produced: " + item);

        notifyAll(); // wake consumer
    }

    // Consumer removes item
    public synchronized int consume() throws InterruptedException {

        while (queue.isEmpty()) {
            System.out.println("Queue empty. Consumer waiting...");
            wait(); // wait until producer produces
        }

        int item = queue.poll();
        System.out.println("Consumed: " + item);

        notifyAll(); // wake producer
        return item;
    }
}

