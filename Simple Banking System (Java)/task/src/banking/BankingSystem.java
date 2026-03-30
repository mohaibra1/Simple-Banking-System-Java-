package banking;

import java.util.*;

public class BankingSystem {
    private Scanner sc = new Scanner(System.in);
    private boolean exit = true;
    private ArrayList<BankAccount> accounts = new ArrayList<>();
    private int  accountNumber = 0;
    private  Random rand = new Random();

    public void startService(){
        while(exit){
            printInstruction();
            String input = sc.nextLine();
            switch (input){
                case "1":
                    createAccount();
                    break;
                case "2":
                    logToAccount();
                    break;
                case "0":
                    exit = false;
                    System.out.println();
                    System.out.println("Bye!");
                    break;
            }

        }
    }

    public void createAccount(){
        System.out.println();
        String cardNumber = generateCardWithPrefix();
        String pin = pinGenerator();

        Customer customer = new Customer("Unknown");
        BankCard bankCard = new BankCard(cardNumber, pin);
        BankAccount bankAccount = new BankAccount(accountNumber++,0, customer);
        bankAccount.addBankCard(bankCard);
        accounts.add(bankAccount);
        customer.getAccounts().add(bankAccount);

        System.out.println("You card has been created");
        System.out.println("Your card number:\n" + cardNumber);
        System.out.println("Your pin:\n" + pin);

        System.out.println();
    }

    public void logToAccount(){
        BankAccount copy;
        try {
            System.out.println();
            System.out.println("Enter your card number:");
            String cardNumber = sc.nextLine();
            System.out.println("Enter pin number:");
            String pinNumber = sc.nextLine();
            //find account
            BankAccount account = getAccount(cardNumber);
            BankCard foundCardNumber = account.getCardNumber(cardNumber);
            if (foundCardNumber == null || !foundCardNumber.getPin().equals(pinNumber)) {

                System.out.println("\nWrong card number or pin\n");
                return;
            }
            copy = account;
            System.out.println();
        }catch(Exception e){
            System.out.println();
            System.out.println("Wrong card number or pin");
            System.out.println();
            return;
        }
        System.out.println();
        System.out.println("You have successfully logged in!");
        System.out.println();

        accountDetails(copy);

    }


    private void accountDetails(BankAccount account){
        boolean stop = false;
        while(!stop){
            printAccountInstruction();
            String input = sc.nextLine();
            switch (input){
                case "1":
                    System.out.println();
                    System.out.println("Balance: " + account.getBalance());
                    break;
                case "2":
                    System.out.println("You have successfully logged out!");
                    stop = true;
                    break;
                case "0":
                    stop = true;
                    exit = false;
                    System.out.println("Bye!");
            }
            System.out.println();
        }
        System.out.println();
    }

    private void printAccountInstruction(){
        String instruction = """
                1. Balance
                2. Log out
                0. Exit""";
        System.out.println(instruction);
    }

    private BankAccount getAccount(String cardNumber){
        for(int i = 0; i < accounts.size(); i++){
            BankCard foundCard = accounts.get(i).getCardNumber(cardNumber);
            if(foundCard != null) {
                return accounts.get(i);
            }
        }
        throw new NullPointerException("");
    }

    public String generateCardWithPrefix() {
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

    private void printInstruction(){
        String instruction = """
                1. Create an account
                2. Log into account
                0. Exit""";
        System.out.println(instruction);
    }
}
