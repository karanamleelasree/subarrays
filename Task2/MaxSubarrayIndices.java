package Task2;

public class MaxSubarrayIndices {
    public static void maxSubarrayIndices(int[] arr) {

    int maxSum = Integer.MIN_VALUE;

    int start = 0;
    int end = 0;

    for (int i = 0; i < arr.length; i++) {

        int sum = 0;

        for (int j = i; j < arr.length; j++) {

            sum += arr[j];

            if (sum > maxSum) {
                maxSum = sum;

                start = i;
                end = j;
            }
        }
    }

    System.out.println("Maximum sum: " + maxSum);
    System.out.println("Starting index: " + start);
    System.out.println("Ending index: " + end);

    System.out.print("Subarray: ");

    for (int i = start; i <= end; i++) {
        System.out.print(arr[i] + " ");
    }
}
}
