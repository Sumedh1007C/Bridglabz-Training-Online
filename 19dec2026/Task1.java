public class Task1 {
    public static void main(String[] args) {

        int[] arr = {180, 220, 195, 310, 275, 200};

        int total = 0;
        int avg = 0;
        int peak = Integer.MIN_VALUE;
        int mm = 0;

        for (int i = 0; i < 6; i++) {
            if (arr[i] > peak) {
                peak = arr[i];
                mm = i + 1;
            }
            total += arr[i];
        }

        avg = total / 6;

        int aboveAvgCount = 0;

        for (int i = 0; i < 6; i++) {
            if (arr[i] > avg) {
                aboveAvgCount++;
            }
        }

        System.out.println("Average Units : " + avg);
        System.out.println("Month " + mm + " ( " + peak + " Units )");
        System.out.println("Count of Units Above Average : " + aboveAvgCount);
    }
}