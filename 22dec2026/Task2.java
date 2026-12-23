import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {
        int start;
        int end;
        int count = 0;

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Starting Number : ");
        start = sc.nextInt();

        System.out.print("Enter Ending Number : ");
        end = sc.nextInt();

        System.out.print("Primes (" + start + "-" + end + ") : ");

        for(int i = start; i <= end; i++) {
            boolean isPrime = true;
            for(int j = 2; j*j <= i; j++) {
                if(i % j == 0) {
                    isPrime = false;
                    break;
                }
            }
            
            if(isPrime) {
                count++;
                System.out.print(i + " ");
            }
        }

        if(count == 0) {
            System.out.print("No Primes ");
        }

        System.out.print("| Count : " + count);

        sc.close();
    }
}
