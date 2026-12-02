package Day_14;

public class Merge_Sort {

    public static void main(String[] args) {
        int arr[] = { 38, 27, 43, 10 };

        mergeSort(arr, 0, arr.length - 1);

        for (int i = 0; i < arr.length; ++i)
            System.out.println(arr[i] + " ");
    }

    // + Function to sort array with merge sort
    public static void mergeSort(int[] arr, int left, int right) {

        if (left < right) {
            int middle = left + (right - left) / 2;

            mergeSort(arr, left, middle);
            mergeSort(arr, middle + 1, right);

            merge(arr, left, middle, right);
        }

        /*
         * In this, we have called mergeSort function 2 times, and merge function 1
         * times,where the dividing the array (mergeSort) completexity is O(LOGN), and
         * merging the array (merge) is O(N), and for space complexity we have used an
         * extra array during merging array.
         * 
         * So,
         * 
         * T.C -> O(NLOGN)
         * S.C -> O(N)
         */
    }

    // + Helper function to merge to subarrays in sorted order.
    public static void merge(int[] arr, int left, int middle, int right) {

        int s1 = middle - left + 1;
        int s2 = right - middle;

        int leftArr[] = new int[s1];
        int rightArr[] = new int[s2];

        for (int i = 0; i < s1; i++) {
            leftArr[i] = arr[left + i];
        }
        for (int j = 0; j < s2; j++) {
            rightArr[j] = arr[middle + 1 + j];
        }

        int i = 0, j = 0, k = left;

        while (i < s1 && j < s2) {
            if (leftArr[i] <= rightArr[j]) {
                arr[k++] = leftArr[i++];
            } else {
                arr[k++] = rightArr[j++];
            }
        }

        while (i < s1) {
            arr[k++] = leftArr[i++];
        }

        while (j < s2) {
            arr[k++] = rightArr[j++];
        }
    }
}
