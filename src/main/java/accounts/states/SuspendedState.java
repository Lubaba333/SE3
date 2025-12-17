package accounts.states;

import accounts.Account;

public class SuspendedState extends AccountState {

    @Override
    public void withdraw(Account account, double amount) {
        throw new IllegalStateException("لا يمكن السحب: الحساب معلق.");
    }

    @Override
    public void deposit(Account account, double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("مبلغ الإيداع يجب أن يكون أكبر من صفر.");
        }

        account.applyBalanceChange(amount);
        System.out.println("تم الإيداع (الحساب معلق). الرصيد الحالي = " + account.getBalance());
    }

    @Override
    public double calculateInterest(Account account) {
        // الحسابات المعلقة لا تحصل على فوائد
        return 0.0;
    }
}
