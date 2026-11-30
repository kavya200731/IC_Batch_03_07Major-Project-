
package payment;

public class CashPayment extends Payment {

    @Override
    public void processPayment(double amount) {
        System.out.println("Cash Payment Successful!");
        System.out.println("Paid Amount: Rs. " + amount);
    }
}
