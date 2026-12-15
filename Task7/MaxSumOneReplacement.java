package Task7;

public class MaxSumOneReplacement {
    
public static long maxSumOneReplacement(int[] arr) {

    long without = arr[0];
    long with = Long.MIN_VALUE / 2;

    long ans = arr[0];

    for (int i = 1; i < arr.length; i++) {

        long newWithout = Math.max(
            arr[i],
            without + arr[i]
        );

        long newWith = Math.max(
            with + arr[i],
            Math.max(
                without + arr[i],
                without
            )
        );

        // Replace current negative element with zero.
        if (arr[i] < 0) {
            newWith = Math.max(newWith, without);
        }

        without = newWithout;
        with = newWith;

        ans = Math.max(ans, Math.max(without, with));
    }

    return ans;
}

}
