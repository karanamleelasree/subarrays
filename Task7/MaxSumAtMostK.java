package Task7;

public class MaxSumAtMostK {
    
public static long maxSumAtMostK(int[] arr, int k) {
    int n = arr.length;

    long[] dp = new long[n];
    dp[0] = arr[0];

    long ans = arr[0];

    for (int i = 1; i < n; i++) {
        dp[i] = Math.max(arr[i], dp[i - 1] + arr[i]);
        ans = Math.max(ans, dp[i]);
    }

    long sum = 0;
    long result = Long.MIN_VALUE;

    for (int i = 0; i < n; i++) {
        sum += arr[i];

        if (i >= k) {
            sum -= arr[i - k];
        }

        result = Math.max(result, sum);
    }

    // Compare against all shorter subarrays too.
    return Math.max(result, ans);
}

}
