public class SearchArray {

    public static int SearchInArray(int[] arr, int key) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == key) {
                return 1;
            }
        }
        return -1;
    }
}