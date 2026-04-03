package banking;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;

public class BankService {

    private Map<String, BankAccount> accountsByCard = new HashMap<>();
    private int accountNumber = 0;
    private Random rand = new Random();
    private BankRepository bankRepository;

    public BankService(BankRepository bankRepository) {
        this.bankRepository = bankRepository;
    }

    public BankCard createAccount() {
        String cardNumber = cardNumberGenerator();
        String pin = pinGenerator();

        Customer customer = new Customer("Unknown");
        BankCard bankCard = new BankCard(cardNumber, pin, 0);
        BankAccount account = new BankAccount(accountNumber++, customer);

        account.addCard(bankCard);
        accountsByCard.put(cardNumber, account);
        bankRepository.addCard(bankCard);

        return bankCard;
    }

    public BankCard login(String cardNumber, String pin) {

        BankCard card = bankRepository.findCard(cardNumber);
        if (card == null || !card.getPin().equals(pin)) {
            return null;
        }

        return card;
    }

    public String cardNumberGenerator() {
        String prefix = "400000";
        int totalLength = 16;
        int[] digits = new int[totalLength];

        // 1. Fill the first 6 digits with the prefix
        for (int i = 0; i < prefix.length(); i++) {
            digits[i] = Character.getNumericValue(prefix.charAt(i));
        }

        // 2. Fill the next 9 digits with random numbers
        for (int i = 6; i < 15; i++) {
            digits[i] = rand.nextInt(10);
        }

        // 3. Calculate the Luhn sum for the first 15 digits
        int sum = 0;
        for (int i = 0; i < 15; i++) {
            int digit = digits[i];

            /*
               In a 16-digit card, we double every digit at an EVEN index
               (0, 2, 4, 6, 8, 10, 12, 14) to follow the right-to-left rule.
            */
            if (i % 2 == 0) {
                digit *= 2;
                if (digit > 9) digit -= 9;
            }
            sum += digit;
        }

        // 4. Determine the 16th digit (the check digit)
        int checkDigit = (10 - (sum % 10)) % 10;
        digits[15] = checkDigit;

        // 5. Build the final String
        StringBuilder sb = new StringBuilder();
        for (int d : digits) sb.append(d);
        return sb.toString();
    }

    private String pinGenerator() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 4; i++) {
            sb.append(rand.nextInt(10));
        }
        return sb.toString();
    }

    public BankAccount getAccount(String cardNumber){
        return accountsByCard.get(cardNumber);
    }

    public int getBalance(BankCard card) {
        BankCard card1 = bankRepository.findCard(card.getCardNumber());
        return card1.getBalance();
    }

    public boolean checkBankDetails(String card) {
        BankCard card1 = bankRepository.findCard(card);
        if(!isValidLuhn(card)){
            System.out.println("Probably you made a mistake in the card number. Please try again!");
            return false;
        }
        if(card1 == null){
            System.out.println("Such a card does not exist.");
            return false;
        }

        return true;
    }

    public boolean isValidLuhn(String cardNumber) {
        int sum = 0;
        boolean alternate = false;

        // loop from right to left
        for (int i = cardNumber.length() - 1; i >= 0; i--) {
            int n = Character.getNumericValue(cardNumber.charAt(i));

            if (alternate) {
                n *= 2;
                if (n > 9) {
                    n -= 9;
                }
            }

            sum += n;
            alternate = !alternate;
        }

        return sum % 10 == 0;
    }

    public void addIncome(BankCard card, int amount) {
        if(!checkBankDetails(card.getCardNumber())){
            return;
        }
        bankRepository.updateAmount(card, amount);
        System.out.println("Income was added!");
    }

    public void doTransfer(BankCard card, String transferCard, int amount) {
        BankCard card1 = bankRepository.findCard(transferCard);
        if(amount > getBalance(card)){
            System.out.println("Not enough money!");
            return;
        }

        bankRepository.transfer(card.getCardNumber(),card1.getCardNumber(), amount);
        System.out.println("Success!");
    }

    public void closeAccount(BankCard card) {
        if(!checkBankDetails(card.getCardNumber())){
            return;
        }
        bankRepository.deleteCard(card.getCardNumber());
        System.out.println("Account has been successfully closed");
    }
}