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
        String cardNumber = cardNumberGenerator();
        int pin = pinGenerator();

        Customer customer = new Customer("Unknown");
        BankCard bankCard = new BankCard(cardNumber, pin);
        BankAccount bankAccount = new BankAccount(accountNumber++,0, customer);
        bankAccount.addBankCard(bankCard);
        accounts.add(bankAccount);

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
            if(foundCardNumber.getPin() != Integer.parseInt(pinNumber)){
                throw new Exception("");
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
            if(cardNumber.equals(foundCard.getCardNumber())){
                return  accounts.get(i);
            }
        }
        throw new NullPointerException("");
    }

    private String cardNumberGenerator(){
        String firstSix = "400000";

        StringBuilder customerNumber = new StringBuilder();
        for(int i = 0; i < 9; i++){
            customerNumber.append(rand.nextInt(10));
        }
        return firstSix + customerNumber.toString() + rand.nextInt(10);
    }

    private int pinGenerator(){
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < 4; i++){
            sb.append(rand.nextInt(10));
        }
        return Integer.parseInt(sb.toString());
    }

    private void printInstruction(){
        String instruction = """
                1. Create an account
                2. Log into account
                0. Exit""";
        System.out.println(instruction);
    }
}
