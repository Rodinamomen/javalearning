package designpatterns.factory;

public class MasterCard extends PaymentMethod {

    public MasterCard(String cardType, String cardNumber, String expiryDate, String cvv) {
        super(cardType, cardNumber, expiryDate, cvv);
    }

    @Override
    public void authorizePayment() {
        System.out.println("Authorizing master card");
    }

    @Override
    public void startMoneyTransfer() {
System.out.println("Starting master card");
    }

    @Override
    public void calculatePaymentFees() {
        System.out.println("Master calculating fees");
    }
}
