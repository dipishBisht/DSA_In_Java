package Day_13;

public class Bubble_Sort {

    public static void main(String[] args) {

        int[] arr = { 4, 1, 3, 6, 9, 2, 7 };
        bubbleSort(arr);
        // for (int i : arr) {
        // System.out.println(i);
        // }
    }

    // + Function to sort array with bubble sort algorithm.
    public static void bubbleSort(int[] arr) {

        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            boolean isSorted = true;
            for (int j = 0; j < n - i - 1; j++) {

                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;

                    isSorted = false;
                }

            }
            if (isSorted)
                break;
        }

        /*
         * Here, the outer loops runs n - 1 times and inner loops runs n - i - 1 times,
         * which is n * n times, and for space we have used some variables.
         * 
         * So,
         * 
         * T.C -> O(N2)
         * S.C -> O(1)
         */
    }
}
