package Day_12;

public class Selection_Sort {

    public static void main(String[] args) {

        int[] arr = { 1, 5, 3, 6, 2, 5 };
        selectionSort(arr);

        for (int i : arr) {
            System.out.println(i);
        }
    }

    // + Function for selection sort.
    public static void selectionSort(int[] arr) {

        for (int i = 0; i < arr.length - 1; i++) {
            int min = i;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] < arr[min])
                    min = j;
            }

            if (min != i) {
                int temp = arr[i];
                arr[i] = arr[min];
                arr[min] = temp;
            }
        }

        /*
         * Here, the outer and inner loop runs n times and for space we have used some
         * variables.
         * 
         * So,
         * 
         * T.C -> O(N2)
         * S.C -> O(1)
         */
    }
}
