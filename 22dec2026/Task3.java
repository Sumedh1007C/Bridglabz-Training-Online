public class Task3 {
    public static void main(String[] args) {

        int[] arr = {0, 14, 0, 28, 9, 0, 35};

        int i = 0, j = 0;

        while(i < arr.length && j < arr.length) {
            if(arr[j] != 0) {
                int temp = arr[j];
                arr[j] = arr[i];
                arr[i] = temp;
                i++;
            }
            
            j++;
        }

        for(int n : arr) {
            System.out.print(n + " ");
        }
    }
}
