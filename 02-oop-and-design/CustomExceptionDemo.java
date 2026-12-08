public class CustomExceptionDemo {
    public static void main(String[] args) {
        BankAccount acc = new BankAccount("Account-1027", 5000);
        double[] requests = {1500, 4000};

        for (double r : requests) {
            try {
                System.out.println("\nRequest to withdraw Rs." + r);
                acc.withdraw(r);
                System.out.println(acc.getHolder() + " withdrew Rs." + r + ". Remaining: Rs." + acc.getBalance());
            } catch (InsufficientBalanceException e) {
                System.out.println("Caught exception: " + e.getMessage());
            } finally {
                System.out.println("Transaction closed (finally block executed)");
            }
        }
    }
}
