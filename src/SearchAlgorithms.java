import java.util.Scanner;

/**
 * Linear Search and Binary Search. Both return the index, or -1 if not found.
 */
public class SearchAlgorithms {
    public static void main(String[] args) {
        int[] arr1 = {26, 54, 16, 10, 18, 22, 55, 30, 14, 11};
        // Binary search needs a sorted array
        int[] arr2 = {16, 18, 22, 25, 31, 35, 55, 62, 79, 98};

        Scanner input = new Scanner(System.in);

        System.out.print("Linear Search - enter a number: ");
        int value1 = input.nextInt();
        System.out.println("Value " + value1 + " -> " + linearSearch(arr1, value1));

        System.out.print("Binary Search - enter a number: ");
        int value2 = input.nextInt();
        System.out.println("Value " + value2 + " -> " + binarySearch(arr2, value2));
    }

    // Linear Search: check every element in order. O(n)
    public static int linearSearch(int[] list, int target) {
        for (int index = 0; index < list.length; index++) {
            if (list[index] == target) {
                return index;
            }
        }
        return -1;
    }

    // Binary Search: compare with the middle and discard half each step. O(log n)
    public static int binarySearch(int[] list, int key) {
        int LI = 0;
        int HI = list.length - 1;

        while (LI <= HI) {
            int mid = (LI + HI) / 2;

            if (list[mid] == key) {
                return mid;
            } else if (key < list[mid]) {
                HI = mid - 1;
            } else {
                LI = mid + 1;
            }
        }
        return -1;
    }
}
