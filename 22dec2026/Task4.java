public class Task4 {
    public static void main(String[] args) {
        int[][] grid = {
            {100, 20, 30},
            {40, 50, 60},
            {70, 80, 90}
        };

        int p = 0, s = 0;

        for(int i = 0; i < grid.length; i++) {
            for(int j = 0; j < grid[i].length; j++) {
                if(i == j) {
                    p += grid[i][j];
                }

                if(i + j == grid.length - 1) {
                    s += grid[i][j];
                }
            }
        }

        System.out.println("Primary Diagonal : " + p);
        System.out.println("Secondary Diagonal : " + s);
    }
}
