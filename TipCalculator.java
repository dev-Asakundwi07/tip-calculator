import java.util.Scanner;

public class TipCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== Tip & Bill Split Calculator ===");

        System.out.print("Enter total bill amount (R): ");
        double bill = readDouble(input);

        System.out.print("Enter tip percentage (e.g. 10, 15): ");
        double tipPercent = readDouble(input);

        System.out.print("Number of people splitting the bill: ");
        while (!input.hasNextInt()) {
            input.next();
            System.out.print("Please enter a whole number: ");
        }
        int people = input.nextInt();

        if (bill < 0 || tipPercent < 0 || people <= 0) {
            System.out.println("Please enter valid positive values (at least 1 person).");
            input.close();
            return;
        }

        double tipAmount = bill * (tipPercent / 100);
        double totalBill = bill + tipAmount;
        double perPerson = totalBill / people;

        System.out.println("\n--- Summary ---");
        System.out.printf("Tip Amount:    R%.2f%n", tipAmount);
        System.out.printf("Total Bill:    R%.2f%n", totalBill);
        System.out.printf("Each Pays:     R%.2f%n", perPerson);

        input.close();
    }

    private static double readDouble(Scanner input) {
        while (true) {
            if (input.hasNextDouble()) {
                double value = input.nextDouble();
                if (Double.isFinite(value)) {
                    return value;
                }
            } else {
                input.next();
            }
            System.out.print("Please enter a number: ");
        }
    }
}
