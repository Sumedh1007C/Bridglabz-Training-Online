import java.util.Scanner;

public class Task6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int m1, m2, m3;

        System.out.print("Enter Student Marks : ");
        m1 = sc.nextInt();
        m2 = sc.nextInt();
        m3 = sc.nextInt();

        double total = m1 + m2 + m3;

        double percentage = (total / 300) * 100;

        double score = percentage / 10;

        if(score >= 8.5 && m1 >= 50 && m2 >= 50 && m3 >= 50) {
            System.out.println("Percentage : " + percentage + "% | " + "Score : " + score + "/10 | " + "Standing : First Division with Distinction");
        }
        else if(score >= 6) {
            System.out.println("Percentage : " + percentage + "% | " + "Score : " + score + "/10 | " + "Standing : First Division");
        }
        else if(score >= 4) {
            System.out.println("Percentage : " + percentage + "% | " + "Score : " + score + "/10 | " + "Standing : Pass");
        }
        else if(score < 4 || m1 < 40 || m2 < 40 || m3 < 40) {
            System.out.println("Percentage : " + percentage + "% | " + "Score : " + score + "/10 | " + "Standing : Fail");
        }

        sc.close();
    }    
}
