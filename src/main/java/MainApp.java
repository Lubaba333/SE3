import accounts.*;
import accounts.states.*;
import currency.Currency;
import transactions.faced.BankFacade;
import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Account savings = new SavingsAccount(
                "A1001",
                "Ghaeda'a",
                500.0,
                new ActiveState(),
                Currency.USD
        );

        Account checking = new CheckingAccount(
                "C2001",
                "Ghaeda'a",
                300.0,
                new ActiveState(),
                Currency.EUR
        );

        BankFacade bank = new BankFacade();

        System.out.println("مرحبًا بك في نظام الحسابات التفاعلي");

        boolean running = true;

        while (running) {
            System.out.println("\nاختر الحساب:");
            System.out.println("1. حساب التوفير");
            System.out.println("2. الحساب الجاري");
            System.out.println("3. تحويل بين الحسابات");
            System.out.println("4. إنهاء البرنامج");

            int choice = scanner.nextInt();

            if (choice == 4) {
                running = false;
                break;
            }

            if (choice == 3) {
                System.out.println("ادخل المبلغ للتحويل:");
                double amount = scanner.nextDouble();
                bank.transfer(savings, checking, amount);
                continue;
            }

            Account selected = (choice == 1) ? savings :
                    (choice == 2) ? checking : null;

            if (selected == null) {
                System.out.println("اختيار غير صحيح!");
                continue;
            }

            System.out.println("اختر العملية: 1. إيداع  2. سحب");
            int action = scanner.nextInt();

            System.out.println("ادخل المبلغ:");
            double amount = scanner.nextDouble();

            if (action == 1) {
                bank.deposit(selected, amount);
            } else if (action == 2) {
                bank.withdraw(selected, amount);
            } else {
                System.out.println("عملية غير صحيحة!");
            }

            System.out.println("الرصيد الحالي = " + selected.getBalance());
        }

        System.out.println("=== تم إنهاء البرنامج ===");
        scanner.close();
    }
}
