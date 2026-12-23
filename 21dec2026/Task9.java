import java.util.Scanner;

public class Task9 {
    public static void main(String[] args) {
        double tempC;

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Temperature (in C) : ");
        tempC = sc.nextDouble();

        double tempF;

        tempF = (9 * tempC / 5) + 32;

        System.out.println("Celcius : " + tempC);
        System.out.println("Fahrenheit : " + tempF);

        if(tempC < 37.5) {
            System.out.println("Normal Reading");
        }
        else {
            System.out.println("Fever Alert");
        }

        sc.close();
    }
}
