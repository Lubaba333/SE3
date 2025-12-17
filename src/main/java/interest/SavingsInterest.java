package interest;

public class SavingsInterest implements InterestStrategy {

    @Override
    public double calculate(double balance) {
        return balance * 0.05;
    }
}
