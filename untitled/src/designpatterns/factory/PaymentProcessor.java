package designpatterns.factory;

public class PaymentProcessor {
    PaymentMethod paymentMethod = null;
    PaymentProcessor(PaymentMethod paymentMethod) {}
    public void processPayment(String cardType, String cardNumber, String Cvv, String ExpiryDate, String amount) {
    // Logic of create the real card andprocessing
     if (cardType.equalsIgnoreCase("VISA")) {
         paymentMethod = new Visa(cardNumber,Cvv,ExpiryDate,amount);
     } else if (cardType.equalsIgnoreCase("MASTERCARD")) {
         paymentMethod = new MasterCard(cardNumber,Cvv,ExpiryDate,amount);
     }else if (cardType.equalsIgnoreCase("AMEX")) {
         paymentMethod = new AmericanCard(cardNumber,Cvv,ExpiryDate,amount);
     }else {
         throw new IllegalArgumentException("Invalid card type");
     }
     paymentMethod.authorizePayment();
     paymentMethod.startMoneyTransfer();
     paymentMethod.calculatePaymentFees();

    }
}
