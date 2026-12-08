public class CircularQueue {
    private final int[] data;
    private int front = 0;
    private int rear = -1;
    private int count = 0;

    public CircularQueue(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Queue capacity must be positive");
        }
        this.data = new int[capacity];
    }

    public boolean enqueue(int x) {
        if (isFull()) {
            return false;
        }
        rear = (rear + 1) % data.length;
        data[rear] = x;
        count++;
        return true;
    }

    public int dequeue() {
        if (isEmpty()) {
            return -1;
        }
        int x = data[front];
        front = (front + 1) % data.length;
        count--;
        return x;
    }

    public int peek() {
        return isEmpty() ? -1 : data[front];
    }

    public boolean isEmpty() {
        return count == 0;
    }

    public boolean isFull() {
        return count == data.length;
    }

    public int size() {
        return count;
    }

    public void display() {
        StringBuilder sb = new StringBuilder("Queue (front -> rear): ");
        for (int i = 0; i < count; i++) {
            sb.append(data[(front + i) % data.length]).append(" ");
        }
        System.out.println(sb.toString().trim());
    }
}
