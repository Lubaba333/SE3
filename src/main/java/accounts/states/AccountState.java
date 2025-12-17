package accounts.states;

import accounts.Account;

public abstract class AccountState {

    // سلوك السحب يختلف حسب حالة الحساب
    public abstract void withdraw(Account account, double amount);

    // سلوك الإيداع يختلف حسب حالة الحساب
    public abstract void deposit(Account account, double amount);

    // حساب الفائدة يختلف حسب حالة الحساب
    public abstract double calculateInterest(Account account);
}
