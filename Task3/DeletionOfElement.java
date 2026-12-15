package Task3;

public class DeletionOfElement {
    
public static int maximumSum(int[] arr) {
    int keep = arr[0];
    int deleted = Integer.MIN_VALUE;

    int ans = arr[0];

    for (int i = 1; i < arr.length; i++) {

        int oldKeep = keep;

        keep = Math.max(arr[i], keep + arr[i]);

        if (deleted == Integer.MIN_VALUE) {
            deleted = oldKeep;
        } else {
            deleted = Math.max(oldKeep, deleted + arr[i]);
        }

        ans = Math.max(ans, Math.max(keep, deleted));
    }

    return ans;
}


}
