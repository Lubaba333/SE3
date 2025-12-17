package currency;

public class CurrencyConverter {

    public double convert(double amount, Currency from, Currency to) {
        double rate = ExchangeRateProvider.getRate(from, to);
        return amount * rate;
    }
}
