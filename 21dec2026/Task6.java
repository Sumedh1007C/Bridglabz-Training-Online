import java.util.Scanner;

public class Task6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double bl;
        double bb;
        double carryBagFee = 5;
        
        System.out.print("Enter Number of Bread Loaves Required : ");
        bl = sc.nextInt();
        
        System.out.print("Enter Number of Butter Buns : ");
        bb = sc.nextInt();

        System.out.println();

        double total = 40*bl + 15*bb + carryBagFee;

        System.out.printf("Bread Loaves (" + bl + " x Rs 40.00) : Rs %.2f%n" , bl*40);
        System.out.printf("Bread Buns (" + bb + " x Rs 15.00) : Rs %.2f%n" , bb*15);

        System.out.println("Carry Bag Fee : Rs " + String.format("%.2f", carryBagFee));
        System.out.println("Total Payable : Rs " + String.format("%.2f", total));

        sc.close();
    }
}
