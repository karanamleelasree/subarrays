public class Maximum {
    public static int maxSubarraySum(int[] arr) {

    int maxSum = Integer.MIN_VALUE;

    for (int i = 0; i < arr.length; i++) {

        for (int j = i; j < arr.length; j++) {

            int sum = 0;

            for (int k = i; k <= j; k++) {
                sum += arr[k];
            }

            maxSum = Math.max(maxSum, sum);
        }
    }

    return maxSum;
}
}
