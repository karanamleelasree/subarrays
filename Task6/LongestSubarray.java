package Task6;
import java.util.*;

public class LongestSubarray {
    

public static int longestAtMostKDistinct(int[] arr, int k) {

    if (k <= 0) {
        return 0;
    }

    HashMap<Integer, Integer> map = new HashMap<>();

    int left = 0;
    int maxLength = 0;

    for (int right = 0; right < arr.length; right++) {

        // Add current element
        map.put(arr[right],
            map.getOrDefault(arr[right], 0) + 1);

        // Shrink window if distinct count > K
        while (map.size() > k) {

            int x = arr[left];

            map.put(x, map.get(x) - 1);

            if (map.get(x) == 0) {
                map.remove(x);
            }

            left++;
        }

        maxLength = Math.max(
            maxLength, right - left + 1
        );
    }

    return maxLength;
}

}
