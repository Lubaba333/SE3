package currency;

import accounts.Account;
import accounts.SavingsAccount;
import accounts.CheckingAccount;
import accounts.states.ActiveState;
import org.junit.jupiter.api.Test;
import transactions.faced.BankFacade;

import static org.junit.jupiter.api.Assertions.*;

public class BankFacadeIntegrationTest {

    @Test
    void testFullFlowWithFacade() {

        Account usdAccount = new SavingsAccount("USD1", "Alice", 1000, new ActiveState(), Currency.USD);
        Account eurAccount = new CheckingAccount("EUR1", "Bob", 500, new ActiveState(), Currency.EUR);

        BankFacade bank = new BankFacade(true);

        bank.deposit(usdAccount, 100);
        assertEquals(1100, usdAccount.getBalance(), 0.001);


        bank.withdraw(usdAccount, 200);
        assertEquals(900, usdAccount.getBalance(), 0.001);


        double amountToTransfer = 300;
        double converted = new currency.CurrencyConverter().convert(amountToTransfer, Currency.USD, Currency.EUR);
        bank.transfer(usdAccount, eurAccount, amountToTransfer);

        assertEquals(600, usdAccount.getBalance(), 0.001);
        assertEquals(500 + converted, eurAccount.getBalance(), 0.001);

        double eurToUsd = 100;
        double convertedBack = new currency.CurrencyConverter().convert(eurToUsd, Currency.EUR, Currency.USD);
        bank.transfer(eurAccount, usdAccount, eurToUsd);

        assertEquals(600 + convertedBack, usdAccount.getBalance(), 0.001);
        assertEquals(500 + converted - eurToUsd, eurAccount.getBalance(), 0.001);
    }
}
