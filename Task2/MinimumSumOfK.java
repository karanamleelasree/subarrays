package Task2;

public class MinimumSumOfK {
    public static int minSumK(int[] arr, int k) {
    if (k <= 0 || k > arr.length) {
        throw new IllegalArgumentException("Invalid k");
    }

    int sum = 0;

    // Calculate first window
    for (int i = 0; i < k; i++) {
        sum += arr[i];
    }

    int minSum = sum;

    // Slide the window
    for (int i = k; i < arr.length; i++) {
        sum += arr[i] - arr[i - k];

        minSum = Math.min(minSum, sum);
    }

    return minSum;
}
}
