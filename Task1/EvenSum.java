public class EvenSum {
    public static void printEvenSumSubarrays(int[] arr) {

    for (int i = 0; i < arr.length; i++) {

        int sum = 0;

        for (int j = i; j < arr.length; j++) {

            sum += arr[j];

            if (sum % 2 == 0) {

                System.out.print("Subarray: ");

                for (int k = i; k <= j; k++) {
                    System.out.print(arr[k] + " ");
                }

                System.out.println(" Sum = " + sum);
            }
        }
    }
}
}
