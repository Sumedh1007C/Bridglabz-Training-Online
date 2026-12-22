import java.util.*;

public class Task4 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int hour;
        int minute;

        System.out.print("Enter Hour : ");
        hour = sc.nextInt();

        System.out.print("Enter Minute : ");
        minute = sc.nextInt();

        double hourAngle = 30 * hour;
        hourAngle += minute * 0.5;

        double minuteAngle = 6 * minute;

        double diff = Math.abs(minuteAngle - hourAngle);

        double angle = Math.min(diff, Math.abs(360 - diff));

        System.out.println("Angle Between Hands : " + angle);

        sc.close();
    }
}