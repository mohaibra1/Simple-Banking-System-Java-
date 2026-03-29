package banking;

public class BankCard {
    private String cardNumber;
    private int pin;

    public BankCard(String cardNumber, int pin) {
        this.cardNumber = cardNumber;
        this.pin = pin;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public int getPin() {
        return pin;
    }

}
