package Task2;

public class Minimum {
    public static int minSubarraySum(int[] arr){
        int minSum =Integer.MAX_VALUE;
        for(int i=0;i<arr.length;i++){
            int sum=0;
            for(int j=i;j<arr.length;j++){
                sum+=arr[j];
                minSum = Math.min(minSum,sum);
            }
        }
        return minSum;
    }
}
