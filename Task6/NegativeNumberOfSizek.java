package Task6;
import java.util.*;

public class NegativeNumberOfSizek {
    

public static void firstNegative(int[] arr, int k) {
    Queue<Integer> q = new LinkedList<>();

    for (int i = 0; i < arr.length; i++) {

        // Add negative element index
        if (arr[i] < 0) {
            q.add(i);
        }

        // Remove elements outside window
        if (!q.isEmpty() && q.peek() <= i - k) {
            q.poll();
        }

        // Process complete window
        if (i >= k - 1) {
            if (q.isEmpty()) {
                System.out.print(0 + " ");
            } else {
                System.out.print(arr[q.peek()] + " ");
            }
        }
    }
}

}
