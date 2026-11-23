package Day_12;

public class Insertion_Sort {

    public static void main(String[] args) {

        int[] arr = { 7, 4, 3, 5, 1, 2 };
        insertionSort(arr);

        for (int i : arr) {
            System.out.println(i);
        }
    }

    // + Function for insertion sort.
    public static void insertionSort(int[] arr) {

        for (int i = 1; i < arr.length; i++) {
            int curr = arr[i];
            int prev = i - 1;

            while (prev >= 0 && arr[prev] > curr) {
                arr[prev + 1] = arr[prev];
                prev--;
            }

            arr[prev + 1] = curr;
        }

        /*
         * Here, the outer for loop runs till n, and inner while loop also nums for n
         * times, and for apce we have used come variables.
         * 
         * So,
         * 
         * T.C -> O(N2)
         * S.c -> O(1)
         */
    }
}
