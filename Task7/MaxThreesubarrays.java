package Task7;

public class MaxThreesubarrays {
    
public static int[] maxThreeSubarrays(int[] nums, int k) {
    int n = nums.length;

    int m = n - k + 1;

    long[] sum = new long[m];

    long window = 0;

    for (int i = 0; i < n; i++) {
        window += nums[i];

        if (i >= k) {
            window -= nums[i - k];
        }

        if (i >= k - 1) {
            sum[i - k + 1] = window;
        }
    }

    int[] left = new int[m];
    int[] right = new int[m];

    int best = 0;

    for (int i = 0; i < m; i++) {
        if (sum[i] > sum[best]) {
            best = i;
        }
        left[i] = best;
    }

    best = m - 1;

    for (int i = m - 1; i >= 0; i--) {
        if (sum[i] >= sum[best]) {
            best = i;
        }
        right[i] = best;
    }

    int[] result = new int[3];
    long maxSum = Long.MIN_VALUE;

    for (int j = k; j < m - k; j++) {

        int i = left[j - k];
        int l = right[j + k];

        long total = sum[i] + sum[j] + sum[l];

        if (total > maxSum) {
            maxSum = total;

            result[0] = i;
            result[1] = j;
            result[2] = l;
        }
    }

    return result;
}

}
