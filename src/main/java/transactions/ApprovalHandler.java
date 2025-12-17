package transactions;

public abstract class ApprovalHandler {

    protected ApprovalHandler next;

    public ApprovalHandler setNext(ApprovalHandler next) {
        this.next = next;
        return next;
    }

    public abstract boolean approve(double amount);
}
