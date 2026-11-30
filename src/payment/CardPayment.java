
package payment;

public class CardPayment extends Payment {

    @Override
    public void processPayment(double amount) {
        System.out.println("Card Payment Successful!");
        System.out.println("Paid Amount: Rs. " + amount);
    }
}
