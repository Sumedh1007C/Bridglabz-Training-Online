import java.util.Scanner;

public class Task4 {
    public static void main(String[] args) {
        char season;
        int roomTemp;

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Season (S/W) : ");
        season = sc.next().charAt(0);

        System.out.print("Enter Room Temperature : ");
        roomTemp = sc.nextInt();

        System.out.println();

        if(season == 'S') {
            if(roomTemp > 28) System.out.println("Season : 'S' (Summer) | Room Temp : " + roomTemp + " C -> " + "Mode : High Cool");
            else if(roomTemp >= 23 && roomTemp <= 28) System.out.println("Season : 'S' (Summer) | Room Temp : " + roomTemp + " C -> " + "Mode : Eco Cool");
            else if(roomTemp < 23) System.out.println("Season : 'S' (Summer) | Room Temp : " + roomTemp + " C -> " + "Mode : Fan Only");
        }
        else {
            if(roomTemp < 16) System.out.println("Season : 'W' (Winter) | Room Temp : " + roomTemp + " C -> " + "Mode : High Heat");
            else if(roomTemp >= 16 && roomTemp <= 22) System.out.println("Season : 'W' (Winter) | Room Temp : " + roomTemp + " C -> " + "Mode : Eco Heat");
            else if(roomTemp > 22) System.out.println("Season : 'W' (Winter) | Room Temp : " + roomTemp + " C -> " + "Mode : Fan Only");
        }

        System.out.println();

        sc.close();
    }
}
