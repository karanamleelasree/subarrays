package Task5;

public class FirstAndLastElementsEqual {
    
public static void printEqualEndsSubarrays(int[] arr) {

    int n = arr.length;

    for (int i = 0; i < n; i++) {

        for (int j = i; j < n; j++) {

            if (arr[i] == arr[j]) {

                for (int k = i; k <= j; k++) {
                    System.out.print(arr[k] + " ");
                }

                System.out.println();
            }
        }
    }
}

}
