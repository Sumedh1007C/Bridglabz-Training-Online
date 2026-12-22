public class Task3 {
    public static void main(String[] args) {

        int[][] mat = {
            {80, 70, 90},
            {60, 80, 70},
            {100, 90, 80}
        };

        int r = mat.length;
        int c = mat[0].length;

        int[] studAvg = new int[r];
        int[] subAvg = new int[c];

        for (int i = 0; i < r; i++) {
            int sum = 0;

            for (int j = 0; j < c; j++) {
                sum += mat[i][j];
            }

            studAvg[i] = sum / c;
        }

        for (int j = 0; j < c; j++) {
            int sum = 0;

            for (int i = 0; i < r; i++) {
                sum += mat[i][j];
            }

            subAvg[j] = sum / r;
        }

        // Output

        for (int i = 0; i < studAvg.length; i++) {
            System.out.print("Student " + (i + 1) + " Avg : " + studAvg[i] + " | ");
        }

        System.out.println();

        for (int i = 0; i < subAvg.length; i++) {
            System.out.print("Subject " + (i + 1) + " Avg : " + subAvg[i] + " | ");
        }
    }
}