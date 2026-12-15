package Task7;

public class MaxNonAdjacentSum {
    
public static long maxNonAdjacentSum(int[] arr) {
    int n = arr.length;

    long prev2 = 0;
    long prev1 = 0;

    for (int i = 0; i < n; i++) {

        long include = prev2 + arr[i];
        long exclude = prev1;

        long current = Math.max(include, exclude);

        prev2 = prev1;
        prev1 = current;
    }

    return prev1;
}

}
