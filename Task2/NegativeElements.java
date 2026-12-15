package Task2;

public class NegativeElements {
    public static int longestNegativeSubarray(int[] arr) {

    int count = 0;
    int maxLength = 0;

    for (int i = 0; i < arr.length; i++) {

        if (arr[i] < 0) {
            count++;

            maxLength = Math.max(maxLength, count);
        } else {
            count = 0;
        }
    }

    return maxLength;
}
}
