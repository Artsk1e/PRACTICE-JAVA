import java.util.*;

public class TipCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the bill amount: ");
        double billAmount = scanner.nextDouble();

        System.out.print("Number of People: ");
        double numPeople = scanner.nextDouble();
        double rawSplit = billAmount/ numPeople;

        double roundedIndividualAmount = Math.ceil(rawSplit);
        double totalCollected = roundedIndividualAmount * numPeople;
        double finalBonusTip = totalCollected - billAmount;

        System.out.printf("Each person should pay: $%.2f\n" , roundedIndividualAmount);
        System.out.printf("Total tip for the server: $%.2f\n" , finalBonusTip);

        scanner.close();
    }
}