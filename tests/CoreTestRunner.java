import com.lab.payment.CardPayment;
import com.lab.payment.CashPayment;
import com.lab.payment.Payment;
import com.lab.payment.UpiPayment;
import java.beans.PropertyVetoException;
import java.io.File;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class CoreTestRunner {
    private static void check(boolean condition, String msg) {
        if (!condition) {
            throw new AssertionError("FAILED: " + msg);
        }
    }

    public static void main(String[] args) throws Exception {
        int passed = 0;

        /* 1. Basics: fibonacci, palindrome, grading, string/array utils */
        check(ControlFlowAndLoops.fibonacci(0) == 0, "fib(0)");
        check(ControlFlowAndLoops.fibonacci(10) == 55, "fib(10)");
        check(ControlFlowAndLoops.isPalindrome("A man, a plan, a canal: Panama"), "palindrome");
        check(!ControlFlowAndLoops.isPalindrome("Java"), "non-palindrome");
        check("B".equals(ControlFlowAndLoops.gradeFromScore(78)), "grade B");
        int[] mm = StringAndArrayOps.minAndMax(new int[]{18, 4, 29, -3, 15});
        check(mm[0] == -3 && mm[1] == 29, "minAndMax");
        check("eroC avaJ".equals(StringAndArrayOps.reverseWithBuilder("Java Core")), "reverseWithBuilder");
        int[][] t = StringAndArrayOps.transposeMatrix(new int[][]{{1, 2, 3}, {4, 5, 6}});
        check(t.length == 3 && t[2][1] == 6, "transposeMatrix");
        passed++;

        /* 2. OOP Polymorphism: Payment interface implementations */
        Payment card = new CardPayment("4532981276541234");
        Payment upi = new UpiPayment("hammad@okbank");
        Payment cash = new CashPayment();
        check(Math.abs(card.totalAmount(1000.0) - 1015.0) < 1e-6, "Card 1.5% fee");
        check(Math.abs(upi.totalAmount(1000.0) - 1000.0) < 1e-6, "UPI zero fee");
        check("Cash".equals(cash.modeName()), "Cash modeName");
        passed++;

        /* 3. Custom Exceptions: BankAccount overdraft guard */
        BankAccount acc = new BankAccount("TestHolder", 5000.0);
        acc.deposit(500.0);
        acc.withdraw(1500.0);
        check(Math.abs(acc.getBalance() - 4000.0) < 1e-6, "balance after withdraw");
        boolean threw = false;
        try {
            acc.withdraw(4500.0);
        } catch (InsufficientBalanceException ex) {
            threw = true;
        }
        check(threw && Math.abs(acc.getBalance() - 4000.0) < 1e-6, "InsufficientBalanceException preserves balance");
        passed++;

        /* 4. JavaBeans bound & vetoable properties */
        StudentBean bean = new StudentBean();
        final List<String> events = new ArrayList<>();
        bean.addPropertyChangeListener(e -> events.add(e.getPropertyName()));
        bean.addVetoableChangeListener(e -> {
            int val = (Integer) e.getNewValue();
            if (val < 0 || val > 100) {
                throw new PropertyVetoException("Out of range", e);
            }
        });
        bean.setName("Hammad");
        bean.setMarks(85);
        boolean vetoed = false;
        try {
            bean.setMarks(110);
        } catch (PropertyVetoException ex) {
            vetoed = true;
        }
        check(vetoed && bean.getMarks() == 85 && events.size() == 2, "StudentBean bound/vetoable listeners");
        passed++;

        /* 5. Stack & CircularQueue */
        ArrayStack stack = new ArrayStack(3);
        check(stack.push(10) && stack.push(20) && stack.push(30), "stack push");
        check(!stack.push(40), "stack overflow guard");
        check(stack.pop() == 30 && stack.peek() == 20 && stack.size() == 2, "stack LIFO");

        CircularQueue queue = new CircularQueue(3);
        check(queue.enqueue(1) && queue.enqueue(2) && queue.enqueue(3), "queue enqueue");
        check(!queue.enqueue(4), "queue full guard");
        check(queue.dequeue() == 1 && queue.enqueue(4) && queue.size() == 3, "queue wraparound");
        check(queue.dequeue() == 2 && queue.dequeue() == 3 && queue.dequeue() == 4, "queue FIFO order");
        passed++;

        /* 6. Thread-safe BoundedBuffer producer/consumer */
        final BoundedBuffer buffer = new BoundedBuffer(3);
        final AtomicInteger sum = new AtomicInteger(0);
        Thread prod = new Thread(() -> {
            try {
                for (int i = 1; i <= 20; i++) buffer.put(i);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });
        Thread cons = new Thread(() -> {
            try {
                for (int i = 1; i <= 20; i++) sum.addAndGet(buffer.take());
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });
        prod.start();
        cons.start();
        prod.join();
        cons.join();
        check(sum.get() == 210 && buffer.size() == 0, "BoundedBuffer sum 1..20 == 210");
        passed++;

        /* 7. File I/O transform */
        File tmp = File.createTempFile("upper_test_", ".txt");
        try {
            try (PrintWriter pw = new PrintWriter(tmp)) {
                pw.println("hello java");
            }
            UpperCaseFile.transformFileToUpperCase(tmp, tmp);
            String out = new String(Files.readAllBytes(tmp.toPath())).trim();
            check("HELLO JAVA".equals(out), "UpperCaseFile conversion");
        } finally {
            tmp.delete();
        }
        passed++;

        System.out.println("All " + passed + " Java core/OOP/concurrency checks passed cleanly.");
    }
}
