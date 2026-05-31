package designpatterns.factory;

public abstract class PaymentMethod {
    private String cardType;
    private String cardNumber;
    private String Cvv;
    private String ExpiryDate;
    public abstract void authorizePayment();
    public abstract void startMoneyTransfer();
    public abstract void calculatePaymentFees();

    public PaymentMethod(String cardType, String cardNumber, String expiryDate, String cvv) {
        this.cardType = cardType;
        this.cardNumber = cardNumber;
        ExpiryDate = expiryDate;
        Cvv = cvv;
    }

    public String getExpiryDate() {
        return ExpiryDate;
    }

    public void setExpiryDate(String expiryDate) {
        ExpiryDate = expiryDate;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public void setCardNumber(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    public String getCardType() {
        return cardType;
    }

    public void setCardType(String cardType) {
        this.cardType = cardType;
    }

    public String getCvv() {
        return Cvv;
    }

    public void setCvv(String cvv) {
        Cvv = cvv;
    }


}
