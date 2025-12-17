package accounts;

import accounts.states.AccountState;
import currency.Currency;

import java.util.ArrayList;
import java.util.List;

public class AccountGroup extends Account {

    private List<Account> accounts = new ArrayList<>();

    public AccountGroup(String groupId, String ownerName, AccountState state, Currency currency) {
        super(groupId, ownerName, 0.0, state,currency);
        // الرصيد في المجموعة يُحسب ديناميكياً وليس ثابتاً
    }

    // إضافة حساب داخل المجموعة
    public void addAccount(Account account) {
        accounts.add(account);
    }

    // إزالة حساب من المجموعة
    public void removeAccount(Account account) {
        accounts.remove(account);
    }

    // حساب الرصيد الكلي للمجموعة
    @Override
    public double getBalance() {
        double total = 0;
        for (Account account : accounts) {
            total += account.getBalance();
        }
        return total;
    }

    // تنفيذ السحب على كل الحسابات بالتدريج (أو كما تريدين لاحقاً)
    @Override
    public void withdraw(double amount) {
        System.out.println("لا يمكن السحب مباشرة من مجموعة حسابات. يجب السحب من حساب محدد.");
    }

    // حساب الفائدة على كل الحسابات داخل المجموعة
    @Override
    public double calculateInterest() {
        double totalInterest = 0;
        for (Account account : accounts) {
            totalInterest += account.calculateInterest();
        }
        return totalInterest;
    }
}
