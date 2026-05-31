package designpatterns.factory;

public class Visa extends PaymentMethod {
    public Visa(String cardType, String cardNumber, String expiryDate, String cvv) {
        super(cardType, cardNumber, expiryDate, cvv);
    }

    @Override
    public void authorizePayment() {
        System.out.println("Visa authorizing");
    }

    @Override
    public void startMoneyTransfer() {
        System.out.println("Visa starting money transfer");
    }

    @Override
    public void calculatePaymentFees() {
        System.out.println("Visa calculating fees");
    }
}
