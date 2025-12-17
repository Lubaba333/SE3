package interest;

public class InvestmentInterest implements InterestStrategy {

    @Override
    public double calculate(double balance) {
        return balance * 0.12;
    }
}
