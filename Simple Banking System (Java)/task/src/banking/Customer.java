package banking;

import java.util.ArrayList;
import java.util.List;

public class Customer {
    private String name;
    private List<BankAccount>  accounts;

    public Customer(String name) {
        this.name = name;
        this.accounts = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public List<BankAccount> getAccounts() {
        return accounts;
    }
}
