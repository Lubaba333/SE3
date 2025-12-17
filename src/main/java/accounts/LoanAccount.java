package accounts;

import accounts.states.AccountState;
import currency.Currency;

public class LoanAccount extends Account {

    public LoanAccount(String accountId, String ownerName, double balance, AccountState state, Currency currency) {
        super(accountId, ownerName, balance, state, currency);
    }

    @Override
    public double calculateInterest() {
        // القروض تُحسب عليها فائدة أعلى: 10%
        return balance * 0.10;
    }
}
