public class StackQueueDemo {
    public static void main(String[] args) {
        System.out.println("----- STACK OPERATIONS -----");
        ArrayStack s = new ArrayStack(4);
        int[] pushVals = {15, 25, 35, 45, 55};
        for (int v : pushVals) {
            if (!s.push(v)) {
                System.out.println("Stack Overflow! Cannot push " + v);
            } else {
                System.out.println("Pushed " + v);
            }
        }
        s.display();
        System.out.println("Popped element : " + s.pop());
        System.out.println("Top element    : " + s.peek());
        s.display();

        System.out.println("\n----- QUEUE OPERATIONS -----");
        CircularQueue q = new CircularQueue(4);
        int[] qVals = {7, 14, 21, 28, 35};
        for (int v : qVals) {
            if (!q.enqueue(v)) {
                System.out.println("Queue Full! Cannot insert " + v);
            } else {
                System.out.println("Enqueued " + v);
            }
        }
        q.display();
        System.out.println("Dequeued element : " + q.dequeue());
        q.enqueue(42);
        q.display();
    }
}
