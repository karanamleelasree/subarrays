package Task7;

public class MaxSumKReplacement {
    
public static long maxSumKReplacement(int[] arr, int k) {

    int n = arr.length;

    long[][] dp = new long[n][k + 1];

    long ans = Long.MIN_VALUE;

    for (int i = 0; i < n; i++) {

        for (int j = 0; j <= k; j++) {

            long value = arr[i];

            // Option 1: Keep current element.
            long keep = value;

            if (i > 0) {
                keep += dp[i - 1][j];
            }

            dp[i][j] = keep;

            // Option 2: Replace current negative element.
            if (arr[i] < 0 && j > 0) {

                long replace = 0;

                if (i > 0) {
                    replace += dp[i - 1][j - 1];
                }

                dp[i][j] = Math.max(
                    dp[i][j],
                    replace
                );
            }

            ans = Math.max(ans, dp[i][j]);
        }
    }

    return ans;
}

    
}
