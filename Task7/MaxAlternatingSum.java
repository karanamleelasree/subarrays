package Task7;

public class MaxAlternatingSum {
    
public static long maxAlternatingSum(int[] arr) {
    int n = arr.length;

    long current = arr[0];
    long ans = arr[0];

    for (int i = 1; i < n; i++) {

        if ((arr[i] >= 0 && arr[i - 1] < 0) ||
            (arr[i] < 0 && arr[i - 1] >= 0)) {

            current += arr[i];

        } else {
            current = arr[i];
        }

        ans = Math.max(ans, current);
    }

    return ans;
}

}
