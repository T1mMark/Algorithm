package recursion;

public class MaxElementRecursive {

    public static void main(String[] args) {
        int[] arr = {6,2,9,4,5,1,7,8,3};
        int max = findMax(arr, arr.length);
        System.out.println("Max value : " + max);
    }

    public static int findMax(int[] arr, int n) {
        if(n == 0 ){
            return Integer.MIN_VALUE;
        }
        int maxInSubArray = findMax(arr, n-1);
        return Math.max(maxInSubArray, arr[n-1]);
    }




}
