package transactions;

public class DirectorApprovalHandler extends ApprovalHandler {

    @Override
    public boolean approve(double amount) {
        System.out.println("Director approved (> 5000)");
        return true;
    }
}
