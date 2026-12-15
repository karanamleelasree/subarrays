package Task6;

public class CountNumberGreaterThanX {
    
public static int countSubarrays(int[] arr, int k, int x) {
    long sum = 0;
    int count = 0;

    for (int i = 0; i < k; i++) {
        sum += arr[i];
    }

    if (sum > x) {
        count++;
    }

    for (int i = k; i < arr.length; i++) {

        sum += arr[i] - arr[i - k];

        if (sum > x) {
            count++;
        }
    }

    return count;
}

}
