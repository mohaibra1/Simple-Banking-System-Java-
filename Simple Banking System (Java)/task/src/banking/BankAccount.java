package banking;

import java.util.ArrayList;
import java.util.List;

public class BankAccount {
    private final List<BankCard> bankCard;
    private final int accountNumber;
    private double balance;
    private Customer owner;

    public BankAccount(int accountNumber, double balance, Customer owner) {
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.owner = owner;
        this.bankCard = new ArrayList<>();
    }

    public double  getBalance() {
        return balance;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public void addCard(BankCard bankCard) {
        this.bankCard.add(bankCard);
    }

    public BankCard getCardNumber(String cardNumber) {
        for(BankCard card : bankCard) {
            if(card.getCardNumber().equals(cardNumber)) {
                return card;
            }
        }
        return null;
    }

    public void addBankCard(BankCard bankCard) {
        this.bankCard.add(bankCard);
    }

    public Customer getOwner() {
        return owner;
    }
    public void setOwner(Customer owner) {
        this.owner = owner;
    }

    public void setBalance(double balance) {
        if(balance < 0) {
            System.out.println("Invalid balance");
            return;
        }
        this.balance = balance;
    }

}
