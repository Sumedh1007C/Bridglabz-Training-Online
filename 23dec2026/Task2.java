import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {
        char room;
        int nights;
        boolean peakSeason;
        boolean weekend;
        boolean breakfast;

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Room Type : (S/D/U)");
        room = sc.next().charAt(0);
        
        while(room != 'S' && room != 'D' && room != 'U') {
            System.out.println("Invalid Room !! Please Select Valid Room Type.");
            System.out.println();

            System.out.print("Enter Room : ");
            room = sc.next().charAt(0);
        }

        System.out.print("Enter Number Of Nights : ");
        nights = sc.nextInt();

        while(nights < 1) {
            System.out.println("Enter Valid Number of Nights !!");
            System.out.println();

            System.out.print("Enter Number Of Nights : ");
            nights = sc.nextInt();
        }


        System.out.print("Peak Season ? : ");
        peakSeason = sc.nextBoolean();

        System.out.print("WeekEnd ? : ");
        weekend = sc.nextBoolean();

        System.out.print("Breakfast ? : ");
        breakfast = sc.nextBoolean();


        double nightlyRate = 0;

        if(room == 'S') nightlyRate += 2500;
        else if(room == 'D') nightlyRate += 4000;
        else if(room == 'U') nightlyRate += 7000;

        if(peakSeason) nightlyRate += nightlyRate / 4;

        if(weekend) nightlyRate += 500;

        if(breakfast) nightlyRate += 350;

        System.out.println();

        System.out.println("Nightly Rate : Rs " + nightlyRate);
        System.out.println(nights + "-Night Total : Rs " + nights * nightlyRate);

        sc.close();
    }    
}
