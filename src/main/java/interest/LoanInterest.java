package interest;

public class LoanInterest implements InterestStrategy {

    @Override
    public double calculate(double balance) {
        return balance * 0.10;
    }
}
