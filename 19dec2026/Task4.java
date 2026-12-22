import java.util.*;

public class Task4 {
    public static void main(String[] args) {

        int[] arr = {3, 1, 3, 2, 1, 3, 4};

        Queue<Integer> order = new LinkedList<>();
        HashMap<Integer, Integer> count = new HashMap<>();

        for (int n : arr) {

            if (!count.containsKey(n)) {
                order.add(n);
                count.put(n, 1);
            } 
            else {
                count.put(n, count.get(n) + 1);
            }
        }

        while (!order.isEmpty()) {

            int player = order.peek();

            System.out.println(player + " -> " + count.get(player) + " player(s)");

            order.poll();
        }
    }
}