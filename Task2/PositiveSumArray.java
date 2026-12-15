package Task2;

public class PositiveSumArray {
    public static int countPositiveSubarrays(int[] arr) {
    int count = 0;

    for (int i = 0; i < arr.length; i++) {
        int sum = 0;

        for (int j = i; j < arr.length; j++) {
            sum += arr[j];

            if (sum > 0) {
                count++;
            }
        }
    }

    return count;
}
}
