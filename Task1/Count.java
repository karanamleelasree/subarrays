public class Count {
    public static int countSubarrays(int[] arr) {
    int n = arr.length;

    return n * (n + 1) / 2;
}
}
