package banking;

import java.util.Scanner;

public class BankingSystem {

    private Scanner sc = new Scanner(System.in);
    private boolean exit = true;
    private BankService bankService;
    private BankRepository bankRepository;

    public void startService(String filename) {
        bankRepository = new BankRepository(filename);
        bankService = new BankService(bankRepository);
        bankRepository.createDatabase();
        while (exit) {
            printInstruction();
            String input = sc.nextLine();

            switch (input) {
                case "1":
                    handleCreateAccount();
                    break;
                case "2":
                    handleLogin();
                    break;
                case "0":
                    exit = false;
                    System.out.println("\nBye!");
                    bankRepository.dropDatabase();
                    break;
            }
        }
    }

    private void handleCreateAccount() {
        System.out.println();

        BankCard card = bankService.createAccount();

        System.out.println("Your card has been created");
        System.out.println("Your card number:\n" + card.getCardNumber());
        System.out.println("Your PIN:\n" + card.getPin());
        System.out.println();
    }

    private void handleLogin() {
        System.out.println();
        System.out.println("Enter your card number:");
        String cardNumber = sc.nextLine();

        System.out.println("Enter your PIN:");
        String pin = sc.nextLine();

        BankCard card = bankService.login(cardNumber, pin);

        if (card == null) {
            System.out.println("\nWrong card number or PIN\n");
            return;
        }

        System.out.println("\nYou have successfully logged in!\n");
        boolean shouldExit = accountMenu(card);

        if(shouldExit) {
            exit = false;
        }

    }

    private boolean accountMenu(BankCard card) {
        boolean cardExists = false;
        while (true) {
            printAccountInstruction();
            String input = sc.nextLine();

            switch (input) {
                case "1":
                    System.out.println("\nBalance: " + bankService.getBalance(card) + "\n");
                    break;
                case "2":
                    System.out.println("\nEnter income:");
                    String amount = sc.nextLine();
                    bankService.addIncome(card, Integer.parseInt(amount));
                    System.out.println();
                    break;
                case "3":
                    System.out.println("\nTransfer\nEnter card number:");
                    String transferCardNumber = sc.nextLine();
                    boolean valid = bankService.checkBankDetails(transferCardNumber);
                    if(!valid) {
                        System.out.println();
                        continue;
                    }
                    System.out.println("Enter how much money you want to transfer:");
                    String transferAmount = sc.nextLine();
                    bankService.doTransfer(card, transferCardNumber, Integer.parseInt(transferAmount));
                    System.out.println();
                    break;
                case "4":
                    bankService.closeAccount(card);
                    System.out.println();
                    return false;
                case "5":
                    System.out.println("\nYou have successfully logged out!\n");
                    return false;
                case "0":
                    System.out.println("\nBye!");
                    return true;
            }
        }
    }

    private void printInstruction() {
        System.out.println("""
                1. Create an account
                2. Log into account
                0. Exit""");
    }

    private void printAccountInstruction() {
        System.out.println("""
                1. Balance
                2. Add income
                3. Do transfer
                4. Close account
                5. Log out
                0. Exit""");
    }
}