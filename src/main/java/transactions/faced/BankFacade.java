package transactions.faced;

import accounts.Account;
import adapters.*;
import transactions.*;

public class BankFacade {

    private TransactionService transactionService;


    public BankFacade() {
        ApprovalHandler auto = new AutoApprovalHandler();
        ApprovalHandler manager = new ManagerApprovalHandler();
        ApprovalHandler director = new DirectorApprovalHandler();
        auto.setNext(manager).setNext(director);

        PaymentGateway gateway = new PaymentGatewayAdapter(new LegacyPaymentSystem());

        transactionService = new TransactionService(auto, gateway);
    }


    public BankFacade(boolean testMode) {
        ApprovalHandler handler;
        PaymentGateway gateway;

        if (testMode) {
            handler = new AlwaysApproveHandler();
            gateway = new NoOpPaymentGateway();
        } else {
            ApprovalHandler auto = new AutoApprovalHandler();
            ApprovalHandler manager = new ManagerApprovalHandler();
            ApprovalHandler director = new DirectorApprovalHandler();
            auto.setNext(manager).setNext(director);

            handler = auto;
            gateway = new PaymentGatewayAdapter(new LegacyPaymentSystem());
        }

        transactionService = new TransactionService(handler, gateway);
    }


    public void deposit(Account account, double amount) {
        transactionService.deposit(account, amount);
    }

    public void withdraw(Account account, double amount) {
        transactionService.withdraw(account, amount);
    }

    public void transfer(Account from, Account to, double amount) {
        transactionService.transfer(from, to, amount);
    }

    // --- Stub Classes للاختبارات ---
    private static class AlwaysApproveHandler extends ApprovalHandler {
        @Override
        public boolean approve(double amount) {
            return true;
        }
    }

    private static class NoOpPaymentGateway implements PaymentGateway {
        @Override
        public void process(double amount) {
            // لا يفعل شيء
        }
    }
}
