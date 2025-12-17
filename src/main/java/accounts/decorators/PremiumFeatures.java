package accounts.decorators;

import accounts.Account;

public class PremiumFeatures extends AccountDecorator {

    // نسبة البونص الإضافية للحسابات الممتازة
    private final double bonusRate = 0.02; // 2%

    public PremiumFeatures(Account account) {
        super(account);
    }

    @Override
    public double calculateInterest() {
        // الفائدة الأصلية
        double baseInterest = decoratedAccount.calculateInterest();

        // البونص الإضافي
        double bonus = decoratedAccount.getBalance() * bonusRate;

        return baseInterest + bonus;
    }

    @Override
    public void withdraw(double amount) {

        decoratedAccount.withdraw(amount);
    }

    @Override
    public void deposit(double amount) {

        decoratedAccount.deposit(amount);
    }
}
