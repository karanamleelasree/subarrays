package Task5;

public class CountSubarraysOdd {
    
public static long countOddSubarrays(int[] arr) {
    long count = 0;
    long consecutive = 0;

    for (int x : arr) {

        if (x % 2 != 0) {
            consecutive++;
            count += consecutive;
        } else {
            consecutive = 0;
        }
    }

    return count;
}

}
