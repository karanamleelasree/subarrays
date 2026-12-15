package Task6;
import java.util.*;

public class MaximumElementSubarray {
    

public static void maxInWindow(int[] arr, int k) {
    Deque<Integer> dq = new ArrayDeque<>();

    for (int i = 0; i < arr.length; i++) {

        // Remove indices outside the window
        while (!dq.isEmpty() && dq.peekFirst() <= i - k) {
            dq.pollFirst();
        }

        // Remove smaller elements
        while (!dq.isEmpty() &&
               arr[dq.peekLast()] <= arr[i]) {
            dq.pollLast();
        }

        dq.offerLast(i);

        // Print maximum for complete windows
        if (i >= k - 1) {
            System.out.print(arr[dq.peekFirst()] + " ");
        }
    }
}

}
