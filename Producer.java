public class Producer implements Runnable {

    private SharedQueue queue;

    public Producer(SharedQueue queue) {
        this.queue = queue;
    }

    @Override
    public void run() {
        int item = 0;

        try {
            while (true) {
                queue.produce(++item);
                Thread.sleep(500); // simulate production time
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
