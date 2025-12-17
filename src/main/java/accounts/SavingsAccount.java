package accounts;

import accounts.states.AccountState;
import accounts.states.ActiveState;
import currency.Currency;

public class SavingsAccount extends Account {

    public SavingsAccount(String id, String owner, double balance, AccountState state, Currency currency) {
        super(id, owner, balance, state, currency);
    }



    @Override
    public double calculateInterest() {
        // فائدة حساب التوفير: 5%
        double rate = 0.05;
        return balance * rate;
    }
}
