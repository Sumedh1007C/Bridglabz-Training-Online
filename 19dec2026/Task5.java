public class Task5 {
    public static void main(String[] args) {

        int[] arr = {1, 2, 4, 5, 6};

        int n = 6;

        int expectedSum = 0;
        int actualSum = 0;

        for (int i = 0; i < 5; i++) {
            actualSum += arr[i];
        }

        expectedSum = n * (n + 1) / 2;

        System.out.println("Missing Seal Number : " + (expectedSum - actualSum));
    }
}