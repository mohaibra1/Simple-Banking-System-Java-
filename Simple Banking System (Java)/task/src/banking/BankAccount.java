package banking;

import java.util.ArrayList;
import java.util.List;

public class BankAccount {

    private final int accountNumber;
    private Customer owner;
    private final List<BankCard> cards;

    public BankAccount(int accountNumber, Customer owner) {
        this.accountNumber = accountNumber;
        this.owner = owner;
        this.cards = new ArrayList<>();
    }

    public void addCard(BankCard card) {
        cards.add(card);
    }

    public BankCard getCard(String cardNumber) {
        for (BankCard card : cards) {
            if (card.getCardNumber().equals(cardNumber)) {
                return card;
            }
        }
        return null;
    }

    public List<BankCard> getCards() {
        return cards;
    }
}