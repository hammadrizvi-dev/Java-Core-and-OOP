public class ArrayStack {
    private final int[] data;
    private int top = -1;

    public ArrayStack(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Stack capacity must be positive");
        }
        this.data = new int[capacity];
    }

    public boolean push(int x) {
        if (isFull()) {
            return false;
        }
        data[++top] = x;
        return true;
    }

    public int pop() {
        if (isEmpty()) {
            return -1;
        }
        return data[top--];
    }

    public int peek() {
        return isEmpty() ? -1 : data[top];
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public boolean isFull() {
        return top == data.length - 1;
    }

    public int size() {
        return top + 1;
    }

    public void display() {
        StringBuilder sb = new StringBuilder("Stack (top -> bottom): ");
        for (int i = top; i >= 0; i--) {
            sb.append(data[i]).append(" ");
        }
        System.out.println(sb.toString().trim());
    }
}
