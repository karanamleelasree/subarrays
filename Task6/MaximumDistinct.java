package Task6;
import java.util.*;

public class MaximumDistinct {
    

public static int maxDistinct(int[] arr, int k) {
    HashMap<Integer, Integer> map = new HashMap<>();

    int maxCount = 0;

    for (int i = 0; i < arr.length; i++) {

        // Add incoming element
        map.put(arr[i],
            map.getOrDefault(arr[i], 0) + 1);

        // Remove outgoing element
        if (i >= k) {
            int old = arr[i - k];

            map.put(old, map.get(old) - 1);

            if (map.get(old) == 0) {
                map.remove(old);
            }
        }

        // Process complete window
        if (i >= k - 1) {
            maxCount = Math.max(maxCount, map.size());
        }
    }

    return maxCount;
}

}
