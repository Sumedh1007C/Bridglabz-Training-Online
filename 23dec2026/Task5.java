import java.util.Scanner;

public class Task5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int permissionCode;

        System.out.print("Enter Permission Code : ");
        permissionCode = sc.nextInt();

        int r = permissionCode;

        String view = "No";
        String edit = "No";
        String delete = "No";

        if(r >= 4) {
            delete = "Yes";
            r -= 4;
        }
        if(r >= 2) {
            edit = "Yes";
            r -= 2;
        }
        if(r >= 1) {
            view = "Yes";
            r -= 1;
        }

        System.out.println("Code " + permissionCode + " -> View : " + view + " | Edit : " + edit + " | Delete : " + delete);

        sc.close();
    }
}
