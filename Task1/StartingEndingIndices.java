public class StartingEndingIndices {
    public static void printSubarraysWithIndices(int[] arr) {

    for (int i = 0; i < arr.length; i++) {
        for (int j = i; j < arr.length; j++) {

            System.out.print("Start = " + i);
            System.out.print(", End = " + j);
            System.out.print(", Subarray = ");

            for (int k = i; k <= j; k++) {
                System.out.print(arr[k] + " ");
            }

            System.out.println();
        }
    }
}
}
