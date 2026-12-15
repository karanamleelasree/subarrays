package Task6;

public class MaximumAverageOfKSubarray {
    
public static double maxAverage(int[] arr, int k) {
    int sum = 0;

    for (int i = 0; i < k; i++) {
        sum += arr[i];
    }

    int maxSum = sum;

    for (int i = k; i < arr.length; i++) {
        sum += arr[i] - arr[i - k];
        maxSum = Math.max(maxSum, sum);
    }

    return (double) maxSum / k;
}

}
