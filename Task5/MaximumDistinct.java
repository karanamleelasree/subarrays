package Task5;
import java.util.*;

public class MaximumDistinct {
    

public static void maxDistinctSubarray(int[] arr) {

    Set<Integer> set = new HashSet<>();

    for (int x : arr) {
        set.add(x);
    }

    System.out.println("Maximum distinct elements: "
                       + set.size());

    System.out.println("Subarray:");

    for (int x : arr) {
        System.out.print(x + " ");
    }
}

}
