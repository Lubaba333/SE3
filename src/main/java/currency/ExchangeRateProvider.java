package currency;

import java.util.HashMap;
import java.util.Map;

public class ExchangeRateProvider {

    private static final Map<String, Double> rates = new HashMap<>();

    static {

        rates.put("USD->USD", 1.0);
        rates.put("USD->EUR", 0.91);
        rates.put("USD->LBP", 89500.0);

        rates.put("EUR->USD", 1.10);
        rates.put("EUR->EUR", 1.0);
        rates.put("EUR->LBP", 98000.0);

        rates.put("LBP->USD", 1 / 89500.0);
        rates.put("LBP->EUR", 1 / 98000.0);
        rates.put("LBP->LBP", 1.0);
    }

    public static double getRate(Currency from, Currency to) {
        return rates.get(from.name() + "->" + to.name());
    }
}
