import java.util.Scanner;

public class ArrayOps {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int arr[] = new int[10];
        for (int i = 0; i < 10; i++){
            arr[i] = sc.nextInt();
        }

        for (int i = 0; i < 10; i++){
            System.out.println(arr[i] + " ");
        }


    }

    public static class MaximumArray {

        public static int findMaximum(int[] arr) {
            int maxm = arr[0];

            for (int i = 1; i < arr.length; i++) {
                if (arr[i] > maxm) {
                    maxm = arr[i];
                }
            }

            return maxm;
        }
    }
}