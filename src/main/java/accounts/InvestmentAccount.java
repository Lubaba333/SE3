package accounts;

import accounts.states.AccountState;
import currency.Currency;

public class InvestmentAccount extends Account {

    public InvestmentAccount(String accountId, String ownerName, double balance, AccountState state, Currency currency) {
        super(accountId, ownerName, balance, state,currency);
    }

    @Override
    public double calculateInterest() {
        // حساب الاستثمار: 12% فائدة
        return balance * 0.12;
    }
}
