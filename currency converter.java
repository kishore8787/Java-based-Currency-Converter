import java.util.*;

public class CurrencyConverter {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // currency rates based on 1 INR
        Map<String, Double> rates = new HashMap<>();
        rates.put("INR", 1.0);
        rates.put("USD", 0.012);
        rates.put("EUR", 0.011);
        rates.put("GBP", 0.0096);
        rates.put("AUD", 0.018);
        rates.put("CAD", 0.016);

        // simple welcome
        System.out.println("------ Currency Converter ------");

        while (true) {

            // showing available currencies
            System.out.println("\nAvailable Currencies:");
            System.out.println("INR, USD, EUR, GBP, AUD, CAD");

            // taking input currency
            System.out.print("\nFrom currency: ");
            String from = sc.next().toUpperCase();

            // taking output currency
            System.out.print("To currency: ");
            String to = sc.next().toUpperCase();

            // check if both currencies exist
            if (!rates.containsKey(from) || !rates.containsKey(to)) {
                System.out.println("Currency not available.");
                continue;
            }

            // amount to convert
            System.out.print("Enter amount: ");
            double amt = sc.nextDouble();

            // converting to INR first
            double inrAmount = amt / rates.get(from);

            // converting INR to target currency
            double finalAmount = inrAmount * rates.get(to);

            System.out.println("\nResult: " + amt + " " + from + " = " + finalAmount + " " + to);

            // ask to continue
            System.out.print("\nDo you want to convert again? (yes/no): ");
            String ch = sc.next().toLowerCase();

            if (ch.equals("no")) {
                System.out.println("Thank you for using the converter.");
                break;
            }
        }

        sc.close();
    }
}
