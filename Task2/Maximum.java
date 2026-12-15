package Task2;

public class Maximum {
    public static int maxSubarraySum(int[] arr) {

        int maxSum = Integer.MIN_VALUE;

        for (int i = 0; i < arr.length; i++) {
            int sum=0;
            for (int j = i; j < arr.length; j++) {

                    sum += arr[j];
                }

                maxSum = Math.max(maxSum, sum);
            }

        return maxSum;
    }

}