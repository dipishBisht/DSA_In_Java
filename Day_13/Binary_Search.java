package Day_13;

public class Binary_Search {

    public static void main(String[] args) {
        int arr[] = { 4, 9, 12, 21, 37, 54, 68 };
        int index = binarySearch(arr, 4);
        System.out.println(index);

    }

    // + Function to search an element with binary search algorithm.
    public static int binarySearch(int[] arr, int target) {

        int left = 0, right = arr.length - 1;

        while (left <= right) {
            int middle = (left + right) / 2;
            if (arr[middle] == target)
                return middle;
            else if (arr[middle] > target)
                right = middle - 1;
            else
                left = middle + 1;
        }

        return -1;

        /*
         * Here the while loop runs until left<=right, and we directly spliting the
         * array into half in each iteration, and for space we have used some variables.
         * 
         * So,
         * 
         * T.C -> O(LOGN)
         * S.C -> O(1)
         */
    }
}
