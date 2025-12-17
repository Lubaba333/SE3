package transactions;

public class AutoApprovalHandler extends ApprovalHandler {

    @Override
    public boolean approve(double amount) {
        if (amount <= 500) {
            System.out.println("Auto-approved (≤ 500)");
            return true;
        }
        return next != null && next.approve(amount);
    }
}
