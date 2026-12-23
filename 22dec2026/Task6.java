import java.util.Scanner;

public class Task6 {
    public static void main(String[] args) {
        int rows;
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter rows : ");
        rows = sc.nextInt();

        for(int i = 0; i < rows; i++) {
            // Print Spaces : 
            for(int j = i+1; j < rows; j++) {
                System.out.print(" ");
            }

            // Print Stars : 
            for(int k = 0; k < (i*2) + 1; k++) {
                System.out.print("*");
            }

            // Print Spaces : 
            for(int j = i+1; j < rows; j++) {
                System.out.print(" ");
            }

            System.out.println();
        }

        sc.close();
    }
}
