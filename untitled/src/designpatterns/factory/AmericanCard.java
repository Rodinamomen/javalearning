package designpatterns.factory;

public class AmericanCard extends PaymentMethod {
    public AmericanCard(String cardType, String cardNumber, String expiryDate, String cvv) {
        super(cardType, cardNumber, expiryDate, cvv);
    }

    @Override
    public void authorizePayment() {
        System.out.println("American calculating payment");
    }

    @Override
    public void startMoneyTransfer() {
    System.out.println("American calculating money transfer");
    }

    @Override
    public void calculatePaymentFees() {
        System.out.println("American calculating fees");
    }
}
