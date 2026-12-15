package Task6;

public class MinimumAverageOfkSubarray {
    
public static double minAverage(int[] arr, int k) {
    int sum = 0;

    for (int i = 0; i < k; i++) {
        sum += arr[i];
    }

    int minSum = sum;

    for (int i = k; i < arr.length; i++) {
        sum += arr[i] - arr[i - k];
        minSum = Math.min(minSum, sum);
    }

    return (double) minSum / k;
}

}
