import java.util.Scanner;

public class Task1 {
    public static void main(String[] args) {
        int a , b , c;

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a : ");
        a = sc.nextInt();

        System.out.print("Enter b : ");
        b = sc.nextInt();

        System.out.print("Enter c : ");
        c = sc.nextInt();

        double D = (b*b) - (4*a*c);

        System.out.println();
        
        
        if(D < 0) {
            System.out.println("Discriminant : " + String.format("%.2f", D));
            System.out.println("Nature : Complex (No Real Roots)");
        }
        else if(D == 0) {
            double root1 = (-b + Math.sqrt(D)) / (2*a);

            System.out.println("Discriminant : " + String.format("%.2f", D));
            System.out.println("Nature : Only One Real Root"); 
            System.out.println("Root 1 : " + root1);
        }
        else {
            double root1 = (-b + Math.sqrt(D)) / (2*a);
            double root2 = (-b - Math.sqrt(D)) / (2*a);

            System.out.println("Discriminant : " + String.format("%.2f", D));
            System.out.println("Nature : Two Real Roots");
            System.out.println("Root 1 : " + root1);
            System.out.println("Root 2 : " + root2);
        }

        sc.close();
    }
}
