package Task5;

public class CountSubarrays {
    
public static long countEvenSubarrays(int[] arr) {
    long count = 0;
    long consecutive = 0;

    for (int x : arr) {

        if (x % 2 == 0) {
            consecutive++;
            count += consecutive;
        } else {
            consecutive = 0;
        }
    }

    return count;
}

}
