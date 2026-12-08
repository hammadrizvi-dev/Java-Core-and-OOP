import com.lab.payment.CardPayment;
import com.lab.payment.CashPayment;
import com.lab.payment.Payment;
import com.lab.payment.UpiPayment;

public class PaymentDemo {
    public static void main(String[] args) {
        Payment[] modes = {
            new UpiPayment("student@okbank"),
            new CardPayment("4532981276541234"),
            new CashPayment()
        };
        double bill = 1200.0;
        for (Payment p : modes) {
            System.out.print("[" + p.modeName() + "] ");
            p.pay(bill);
        }
    }
}
