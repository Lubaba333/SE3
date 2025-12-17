package accounts.states;

import accounts.Account;

public class ClosedState extends AccountState {

    @Override
    public void withdraw(Account account, double amount) {
        throw new IllegalStateException("الحساب مغلق ولا يمكن إجراء عمليات.");
    }

    @Override
    public void deposit(Account account, double amount) {
        throw new IllegalStateException("الحساب مغلق ولا يمكن إجراء عمليات.");
    }

    @Override
    public double calculateInterest(Account account) {
        return 0.0; // الحساب المغلق لا يحقق أي فائدة
    }
}
