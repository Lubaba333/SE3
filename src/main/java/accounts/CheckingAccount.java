package accounts;

import accounts.states.AccountState;
import currency.Currency;

public class CheckingAccount extends Account {

    private double fee = 5.0; // رسوم بسيطة على الحساب الجاري مثال

    public CheckingAccount(String accountId, String ownerName, double balance, AccountState state, Currency currency) {
        super(accountId, ownerName, balance, state,currency);
    }

    @Override
    public double calculateInterest() {
        return 0; // الحساب الجاري غالبًا بدون فوائد
    }
}
