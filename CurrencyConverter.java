import java.util.Scanner;
public class CurrencyConverter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        
        System.out.print("Enter your currency (USD, INR, EUR): ");
        String fromCurrency = sc.next().toUpperCase();
        System.out.print("Enter currency to convert into (USD, INR, EUR): ");
        String toCurrency = sc.next().toUpperCase();
        System.out.print("Enter amount: ");
        double amount = sc.nextDouble();
        double usdToInr = 83.0;
        double usdToEur = 0.92;
        double eurToInr = 90.0;

        double converted = 0;
        if (fromCurrency.equals("USD") && toCurrency.equals("INR")) {
            converted = amount * usdToInr;
        } else if (fromCurrency.equals("INR") && toCurrency.equals("USD")) {
            converted = amount / usdToInr;
        } else if (fromCurrency.equals("USD") && toCurrency.equals("EUR")) {
            converted = amount * usdToEur;
        } else if (fromCurrency.equals("EUR") && toCurrency.equals("USD")) {
            converted = amount / usdToEur;
        } else if (fromCurrency.equals("EUR") && toCurrency.equals("INR")) {
            converted = amount * eurToInr;
        } else if (fromCurrency.equals("INR") && toCurrency.equals("EUR")) {
            converted = amount / eurToInr;
        } else if (fromCurrency.equals(toCurrency)) {
            converted = amount; 
        } else {
            System.out.println("Sorry, that conversion is not available.");
            return;
        }

        
        System.out.println(amount + " " + fromCurrency + " = " + converted + " " + toCurrency);

        sc.close();
    }
}


