package accounts.decorators;

import accounts.Account;
import accounts.states.AccountState;
import currency.Currency;

public abstract class AccountDecorator extends Account {

    protected Account decoratedAccount;

    public AccountDecorator(Account decoratedAccount) {
        super(
                decoratedAccount.getAccountId(),
                decoratedAccount.getOwnerName(),
                decoratedAccount.getBalance(),
                decoratedAccount.getState(),
                decoratedAccount.getCurrency() // ← أضفنا العملة
        );

        this.decoratedAccount = decoratedAccount;
    }

    @Override
    public double getBalance() {
        return decoratedAccount.getBalance();
    }

    @Override
    public void deposit(double amount) {
        decoratedAccount.deposit(amount);
    }

    @Override
    public void withdraw(double amount) {
        decoratedAccount.withdraw(amount);
    }

    @Override
    public void setState(AccountState state) {
        decoratedAccount.setState(state);
    }

    @Override
    public Currency getCurrency() {
        return decoratedAccount.getCurrency();
    }
}
