package accounts.states;

import accounts.Account;

public class ActiveState extends AccountState {

    @Override
    public void withdraw(Account account, double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("مبلغ السحب يجب أن يكون أكبر من صفر.");
        }

        if (amount > account.getBalance()) {
            throw new IllegalArgumentException("الرصيد غير كافٍ للسحب.");
        }

        account.applyBalanceChange(-amount);
        System.out.println("تم السحب. الرصيد الحالي = " + account.getBalance());
    }

    @Override
    public void deposit(Account account, double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("مبلغ الإيداع يجب أن يكون أكبر من صفر.");
        }

        account.applyBalanceChange(amount);
    }

    @Override
    public double calculateInterest(Account account) {
        // الحسابات العادية تحسب فائدة من داخل الحساب نفسه
        return account.calculateInterest();
    }
}
