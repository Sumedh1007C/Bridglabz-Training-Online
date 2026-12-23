public class Task1 {
    public static void main(String[] args) {
        int[] arr = {153,240,370};

        for(int i = 0; i < arr.length; i++) {
            int newNum = 0;
            int n = arr[i];

            while(n > 0) {
                int d = n % 10;
                newNum += (d*d*d);
                n /= 10;
            }

            if(newNum == arr[i]) {
                System.out.println(arr[i] + " -> Special Match");
            }
            else {
                System.out.println(arr[i] + " -> Regular Match");
            }
        }
    }
}
