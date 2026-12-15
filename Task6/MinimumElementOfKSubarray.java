package Task6;
import java.util.*;

public class MinimumElementOfKSubarray {
    

public static void minInWindow(int[] arr, int k) {
    Deque<Integer> dq = new ArrayDeque<>();

    for (int i = 0; i < arr.length; i++) {

        // Remove indices outside window
        while (!dq.isEmpty() && dq.peekFirst() <= i - k) {
            dq.pollFirst();
        }

        // Remove larger elements
        while (!dq.isEmpty() &&
               arr[dq.peekLast()] >= arr[i]) {
            dq.pollLast();
        }

        dq.offerLast(i);

        // Print minimum
        if (i >= k - 1) {
            System.out.print(arr[dq.peekFirst()] + " ");
        }
    }
}

}
