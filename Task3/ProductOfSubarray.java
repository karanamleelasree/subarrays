package Task3;

public class ProductOfSubarray {
    public static void subarrayProducts(int[] arr) {

    for (int i = 0; i < arr.length; i++) {

        long product = 1;

        for (int j = i; j < arr.length; j++) {

            product *= arr[j];

            System.out.print("Subarray: ");

            for (int k = i; k <= j; k++) {
                System.out.print(arr[k] + " ");
            }

            System.out.println(" Product = " + product);
        }
    }
}
}
