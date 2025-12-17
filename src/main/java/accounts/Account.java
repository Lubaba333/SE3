package accounts;

import accounts.states.AccountState;
import currency.Currency;

public abstract class Account {

    protected String accountId;
    protected String ownerName;
    public double balance;
    protected AccountState state;
    protected Currency currency;

    public Account(String accountId, String ownerName, double balance, AccountState state, Currency currency) {
        this.accountId = accountId;
        this.ownerName = ownerName;
        this.balance = balance;
        this.state = state;
        this.currency = currency;
    }

    public Currency getCurrency() {
        return currency;
    }

    public String getAccountId() {
        return accountId;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public double getBalance() {
        return balance;
    }

    public void setState(AccountState newState) {
        this.state = newState;
    }
    public AccountState getState() {
        return state;
    }
    public void applyBalanceChange(double delta) {
        this.balance += delta;
    }


    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("مبلغ الإيداع يجب أن يكون أكبر من صفر.");
        }

        applyBalanceChange(amount);
    }

    public void withdraw(double amount) {
        state.withdraw(this, amount);
    }


    public abstract double calculateInterest();

    public void displayInfo() {
    }
}
