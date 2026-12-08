public class ProducerConsumerDemo {
    public static void main(String[] args) throws InterruptedException {
        final BoundedBuffer buffer = new BoundedBuffer(3);

        Thread producer = new Thread(() -> {
            try {
                for (int i = 101; i <= 106; i++) {
                    buffer.put(i);
                    System.out.println("Produced " + i);
                    Thread.sleep(30);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        Thread consumer = new Thread(() -> {
            try {
                for (int i = 0; i < 6; i++) {
                    int val = buffer.take();
                    System.out.println("Consumed " + val);
                    Thread.sleep(60);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        producer.start();
        consumer.start();
        producer.join();
        consumer.join();
        System.out.println("Both threads finished.");
    }
}
