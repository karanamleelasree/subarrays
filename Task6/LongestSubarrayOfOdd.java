package Task6;

public class LongestSubarrayOfOdd {
    
public static int longestAtMostKOdd(int[] arr, int k) {

    int left = 0;
    int oddCount = 0;
    int maxLength = 0;

    for (int right = 0; right < arr.length; right++) {

        // Count odd elements
        if (arr[right] % 2 != 0) {
            oddCount++;
        }

        // Shrink window
        while (oddCount > k) {

            if (arr[left] % 2 != 0) {
                oddCount--;
            }

            left++;
        }

        maxLength = Math.max(
            maxLength, right - left + 1
        );
    }

    return maxLength;
}

}
