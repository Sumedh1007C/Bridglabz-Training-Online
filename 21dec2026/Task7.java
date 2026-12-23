import java.util.Scanner;

public class Task7 {
    public static void main(String[] args) {
        double distance;
        double mileage;
        double fuelPrice;
        int friends;

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Distance : ");
        distance = sc.nextDouble();

        System.out.print("Enter Mileage : ");
        mileage = sc.nextDouble();

        System.out.print("Enter Fuel price (per litre/unit) : ");
        fuelPrice = sc.nextDouble();

        System.out.print("Enter Number of Friends : ");
        friends = sc.nextInt();

        double fuelNeeded = distance / mileage;
        double totalFuelCost = fuelNeeded * fuelPrice;
        double sharePerHead = totalFuelCost / friends;

        System.out.println();

        System.out.println("Fuel Needed : " + fuelNeeded + " Units");
        System.out.println("Total Fuel Cost : Rs " + totalFuelCost);
        System.out.println("Share Per Head : Rs " + sharePerHead);

        sc.close();
    }
}
