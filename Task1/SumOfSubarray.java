public class SumOfSubarray {
    public static void subarraySums(int[] arr) {

    for (int i = 0; i < arr.length; i++) {

        int sum = 0;

        for (int j = i; j < arr.length; j++) {

            sum += arr[j];

            System.out.println(sum);
        }
    }
}
}
