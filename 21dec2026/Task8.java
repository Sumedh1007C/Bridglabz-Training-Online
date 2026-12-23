import java.util.Scanner;

public class Task8 {
    public static void main(String[] args) {
        int totalEggs;

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Number of Eggs : ");
        totalEggs = sc.nextInt();

        System.out.println("Total Eggs : " + totalEggs);
        System.out.println("Full Trays (12) : " + totalEggs / 12);
        System.out.println("Leftover Eggs : " + totalEggs % 12);

        sc.close();
    }
}
