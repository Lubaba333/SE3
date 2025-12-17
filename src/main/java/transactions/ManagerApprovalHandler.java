package transactions;

public class ManagerApprovalHandler extends ApprovalHandler {

    @Override
    public boolean approve(double amount) {
        if (amount <= 5000) {
            System.out.println("Manager approved (≤ 5000)");
            return true;
        }
        return next != null && next.approve(amount);
    }
}
