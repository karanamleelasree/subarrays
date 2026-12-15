package Task3;

public class OverlappingSubarrays {
    
public static int maxTwoSubarrays(int[] arr) {
    int n = arr.length;

    if (n < 2) {
        throw new IllegalArgumentException(
            "Array must contain at least 2 elements"
        );
    }

    int[] left = new int[n];
    int[] right = new int[n];

    // Maximum subarray sum ending at or before i
    int curr = arr[0];
    left[0] = curr;

    for (int i = 1; i < n; i++) {
        curr = Math.max(arr[i], curr + arr[i]);
        left[i] = Math.max(left[i - 1], curr);
    }

    // Maximum subarray sum starting at or after i
    curr = arr[n - 1];
    right[n - 1] = curr;

    for (int i = n - 2; i >= 0; i--) {
        curr = Math.max(arr[i], curr + arr[i]);
        right[i] = Math.max(right[i + 1], curr);
    }

    // Find maximum sum of two non-overlapping subarrays
    int ans = Integer.MIN_VALUE;

    for (int i = 0; i < n - 1; i++) {
        ans = Math.max(
            ans,
            left[i] + right[i + 1]
        );
    }

    return ans;
}

}
