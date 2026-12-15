package Task5;
import java.util.*;

public class Shortestsubarray {
    

public static int shortestSubarray(int[] arr) {

    Set<Integer> distinct = new HashSet<>();

    for (int x : arr) {
        distinct.add(x);
    }

    int required = distinct.size();

    Map<Integer, Integer> map = new HashMap<>();

    int left = 0;
    int minLength = arr.length;

    for (int right = 0; right < arr.length; right++) {

        map.put(arr[right],
            map.getOrDefault(arr[right], 0) + 1);

        while (map.size() == required) {

            minLength = Math.min(
                minLength, right - left + 1
            );

            int x = arr[left];

            map.put(x, map.get(x) - 1);

            if (map.get(x) == 0) {
                map.remove(x);
            }

            left++;
        }
    }

    return minLength;
}

}
