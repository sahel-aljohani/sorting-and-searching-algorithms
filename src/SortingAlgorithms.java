import java.util.Arrays;

/**
 * Bubble, Selection and Insertion Sort on integer arrays.
 */
public class SortingAlgorithms {
    public static void main(String[] args) {
        int[] arr1 = {29, 10, 14, 37, 13, 25, 5, 31};
        int[] arr2 = {64, 25, 12, 22, 11, 90, 33, 17};
        int[] arr3 = {12, 11, 13, 5, 6, 7, 15, 9};

        System.out.println("Bubble Sort");
        System.out.println("Before: " + Arrays.toString(arr1));
        bubble_sort(arr1);
        System.out.println("After:  " + Arrays.toString(arr1));

        System.out.println("\nSelection Sort");
        System.out.println("Before: " + Arrays.toString(arr2));
        selection_sort(arr2);
        System.out.println("After:  " + Arrays.toString(arr2));

        System.out.println("\nInsertion Sort");
        System.out.println("Before: " + Arrays.toString(arr3));
        insertion_sort(arr3);
        System.out.println("After:  " + Arrays.toString(arr3));
    }

    // Bubble Sort: swap neighbours that are out of order; the largest value
    // moves to the end on each pass. O(n^2)
    public static void bubble_sort(int[] arr) {
        int size = arr.length;
        for (int i = 0; i < size - 1; i++) {
            for (int j = 0; j < size - (i + 1); j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    // Selection Sort: find the smallest remaining value and swap it into place. O(n^2)
    public static void selection_sort(int[] arr) {
        int size = arr.length;
        for (int i = 0; i < size; i++) {
            int min = i;
            for (int j = i + 1; j < size; j++) {
                if (arr[j] < arr[min]) {
                    min = j;
                }
            }
            int temp = arr[min];
            arr[min] = arr[i];
            arr[i] = temp;
        }
    }

    // Insertion Sort: shift larger values right and insert the current value
    // into the sorted part. O(n^2), O(n) if already sorted
    public static void insertion_sort(int[] arr) {
        int size = arr.length;
        for (int i = 1; i < size; i++) {
            int j = i;
            int temp = arr[i];
            while (j > 0 && temp < arr[j - 1]) {
                arr[j] = arr[j - 1];
                j--;
            }
            arr[j] = temp;
        }
    }
}
