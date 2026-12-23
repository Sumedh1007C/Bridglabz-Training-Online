import java.util.Scanner;

public class Task3 {
    public static void main(String[] args) {
        int x1 , y1;
        int x2 , y2;
        int x3 , y3;
        int x4 , y4;

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter x1 , y1 : ");
        x1 = sc.nextInt();
        y1 = sc.nextInt();

        System.out.print("Enter x2 , y2 : ");
        x2 = sc.nextInt();
        y2 = sc.nextInt();

        System.out.print("Enter x3 , y3 : ");
        x3 = sc.nextInt();
        y3 = sc.nextInt();

        System.out.print("Enter x4 , y4 : ");
        x4 = sc.nextInt();
        y4 = sc.nextInt();

        int width = Math.min(x2,x4) - Math.max(x1,x3);
        int height = Math.min(y2,y4) - Math.max(y1,y3);

        System.out.println();

        if(width < 0 || height < 0) System.out.println("Zones Overlap : No");
        else {
            System.out.println("Zones Overlap : Yes");
            System.out.println("Overlap Area : " + width*height + " sq.m");
        }

        sc.close();
    }
}
