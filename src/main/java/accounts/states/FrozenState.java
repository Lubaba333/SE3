package accounts.states;

import accounts.Account;

public class FrozenState extends AccountState {

    @Override
    public void withdraw(Account account, double amount) {
        throw new IllegalStateException("لا يمكن السحب: الحساب مجمّد.");
    }

    @Override
    public void deposit(Account account, double amount) {
        throw new IllegalStateException("لا يمكن الإيداع: الحساب مجمّد.");
    }

    @Override
    public double calculateInterest(Account account) {
        // الحساب المجمّد لا يحقق فوائد
        return 0.0;
    }
}
