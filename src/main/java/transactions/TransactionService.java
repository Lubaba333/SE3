package transactions;

import accounts.Account;
import adapters.PaymentGateway;
import currency.CurrencyConverter;

public class TransactionService {

    private ApprovalHandler approvalChain;
    private PaymentGateway paymentGateway;

    public TransactionService(ApprovalHandler approvalChain, PaymentGateway paymentGateway) {
        this.approvalChain = approvalChain;
        this.paymentGateway = paymentGateway;
    }

    public void deposit(Account account, double amount) {
        account.deposit(amount);
        System.out.println("Deposit completed. New balance = " + account.getBalance());
    }

    public void withdraw(Account account, double amount) {
        if (approvalChain.approve(amount)) {
            account.withdraw(amount);
            System.out.println("Withdrawal completed. New balance = " + account.getBalance());
        }
    }
    public void transfer(Account from, Account to, double amount) {
        if (from.getCurrency() == to.getCurrency()) {
            withdraw(from, amount);
            deposit(to, amount);
        } else {
            CurrencyConverter converter = new CurrencyConverter();
            double convertedAmount = converter.convert(amount, from.getCurrency(), to.getCurrency());

            System.out.println("Converted " + amount + " " + from.getCurrency() +
                    " → " + convertedAmount + " " + to.getCurrency());


            if (approvalChain.approve(amount)) {
                from.withdraw(amount);
                System.out.println("Withdrawal completed. New balance = " + from.getBalance());
            }

            to.deposit(convertedAmount);
            System.out.println("Deposit completed. New balance = " + to.getBalance());
        }

        System.out.println("Cross-currency transfer completed.");
    }


}
