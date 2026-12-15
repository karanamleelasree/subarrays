public class Minimum {
    public static int minSubarraySum(int[] arr) {

    int minSum = Integer.MAX_VALUE;

    for (int i = 0; i < arr.length; i++) {

        for (int j = i; j < arr.length; j++) {

            int sum = 0;

            for (int k = i; k <= j; k++) {
                sum += arr[k];
            }

            minSum = Math.min(minSum, sum);
        }
    }

    return minSum;
}
}
