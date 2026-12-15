package Task7;

public class MaxTwoSubarrays {
    
public static long maxTwoSubarrays(int[] arr, int L, int M) {
    int n = arr.length;

    long[] prefix = new long[n + 1];

    for (int i = 0; i < n; i++) {
        prefix[i + 1] = prefix[i] + arr[i];
    }

    long ans = Long.MIN_VALUE;

    // L-length subarray before M-length subarray
    long bestL = Long.MIN_VALUE;

    for (int i = L + M; i <= n; i++) {

        bestL = Math.max(bestL,
                prefix[i - M] - prefix[i - M - L]);

        long currentM = prefix[i] - prefix[i - M];

        ans = Math.max(ans, bestL + currentM);
    }

    // M-length subarray before L-length subarray
    long bestM = Long.MIN_VALUE;

    for (int i = L + M; i <= n; i++) {

        bestM = Math.max(bestM,
                prefix[i - L] - prefix[i - L - M]);

        long currentL = prefix[i] - prefix[i - L];

        ans = Math.max(ans, bestM + currentL);
    }

    return ans;
}

}
