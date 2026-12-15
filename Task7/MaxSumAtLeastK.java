package Task7;

public class MaxSumAtLeastK {
    
public static long maxSumAtLeastK(int[] arr, int k) {
    int n = arr.length;

    long[] kadane = new long[n];
    kadane[0] = arr[0];

    for (int i = 1; i < n; i++) {
        kadane[i] = Math.max(arr[i], kadane[i - 1] + arr[i]);
    }

    long sum = 0;
    for (int i = 0; i < k; i++) {
        sum += arr[i];
    }

    long ans = sum;

    for (int i = k; i < n; i++) {
        sum += arr[i] - arr[i - k];

        long candidate = sum;
        if (i - k >= 0) {
            candidate += Math.max(0, kadane[i - k]);
        }

        ans = Math.max(ans, candidate);
    }

    return ans;
}

}
