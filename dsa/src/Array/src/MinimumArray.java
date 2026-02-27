public class MinimumArray {

    public static int findsmallestArray(int[] arr) {
        int minm = arr[0];

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < minm) {
                minm = arr[i];
            }
        }

        return minm;
    }
}