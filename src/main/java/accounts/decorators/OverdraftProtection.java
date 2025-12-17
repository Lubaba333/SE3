package accounts.decorators;

import accounts.Account;

public class OverdraftProtection extends AccountDecorator {

    private double overdraftLimit = 200.0;

    public OverdraftProtection(Account account) {
        super(account);
    }


    @Override
    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("مبلغ السحب يجب أن يكون أكبر من صفر.");
        }

        double available = decoratedAccount.getBalance() + overdraftLimit;

        if (amount > available) {
            throw new IllegalArgumentException("فشل السحب: تجاوزت حد السحب على المكشوف.");
        }

        // خصم المبلغ بشكل صحيح
        decoratedAccount.applyBalanceChange(-amount);

        System.out.println("تم السحب باستخدام Overdraft. الرصيد الحالي = "
                + decoratedAccount.getBalance());
    }


    @Override
    public double calculateInterest() {
        return decoratedAccount.calculateInterest();
    }
}
