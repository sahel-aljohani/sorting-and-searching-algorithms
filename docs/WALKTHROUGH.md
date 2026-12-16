**English** | [العربية](WALKTHROUGH.ar.md)

# Code Walkthrough — Sorting and Searching Algorithms

Each algorithm is explained with its code, the idea, and a trace on the same array used in `main`.

**Contents**
- Sorting: [Bubble Sort](#1-bubble-sort) · [Selection Sort](#2-selection-sort) · [Insertion Sort](#3-insertion-sort)
- Searching: [Linear Search](#4-linear-search) · [Binary Search](#5-binary-search)
- [Comparison](#6-comparison)

---

## The `main` method of `SortingAlgorithms`
```java
int[] arr1 = {29, 10, 14, 37, 13, 25, 5, 31};
...
System.out.println("Before: " + Arrays.toString(arr1));
bubble_sort(arr1);
System.out.println("After:  " + Arrays.toString(arr1));
```
`Arrays.toString` prints an array as `[29, 10, ...]`. The sort methods return nothing (`void`) — they change the array **in place**, because Java passes a reference to the same array.

---

## 1. Bubble Sort
```java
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
```
**Idea:** compare each pair of neighbours and swap them if the left one is bigger. After each pass, the largest remaining value has "bubbled" to the end.

- **Outer loop (`i`)** — the number of passes: `size - 1` passes are enough.
- **Inner loop (`j`)** — walks through the unsorted part. `size - (i + 1)` gets shorter each pass, because the last `i` elements are already in place.
- **Swap** — `temp` keeps a copy of `arr[j]` so it is not lost when `arr[j]` is overwritten.

**Trace** on `[29, 10, 14, 37, 13, 25, 5, 31]`:

| After pass | Array | Fixed at the end |
|---|---|---|
| 1 | [10, 14, 29, 13, 25, 5, 31, **37**] | 37 |
| 2 | [10, 14, 13, 25, 5, 29, **31, 37**] | 31 |
| 3 | [10, 13, 14, 5, 25, **29, 31, 37**] | 29 |
| 4 | [10, 13, 5, 14, **25, 29, 31, 37**] | 25 |
| 5 | [10, 5, 13, **14, 25, 29, 31, 37**] | 14 |
| 6 | [5, 10, **13, 14, 25, 29, 31, 37**] | 13 |
| 7 | [**5, 10, 13, 14, 25, 29, 31, 37**] | done |

---

## 2. Selection Sort
```java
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
```
**Idea:** for each position `i`, find the smallest value in the rest of the array and swap it into position `i`.

- `min` stores the **index** of the smallest value found so far, starting with `i`.
- The inner loop searches from `i + 1` to the end and updates `min` when it finds something smaller.
- After the search, one swap puts the smallest value at `i`.
- It makes at most one swap per position, which is fewer swaps than Bubble Sort.

**Trace** on `[64, 25, 12, 22, 11, 90, 33, 17]`:

| i | Smallest found | Array after the swap |
|---|---|---|
| 0 | 11 | [**11**, 25, 12, 22, 64, 90, 33, 17] |
| 1 | 12 | [11, **12**, 25, 22, 64, 90, 33, 17] |
| 2 | 17 | [11, 12, **17**, 22, 64, 90, 33, 25] |
| 3 | 22 | [11, 12, 17, **22**, 64, 90, 33, 25] (already in place) |
| 4 | 25 | [11, 12, 17, 22, **25**, 90, 33, 64] |
| 5 | 33 | [11, 12, 17, 22, 25, **33**, 90, 64] |
| 6 | 64 | [11, 12, 17, 22, 25, 33, **64**, 90] |

---

## 3. Insertion Sort
```java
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
```
**Idea:** the left part of the array is always sorted. Take the next value and slide it left into its correct place — like sorting playing cards in your hand.

- The loop starts at `i = 1`, because one element alone is already sorted.
- `temp` holds the value being inserted.
- The `while` loop shifts every bigger value one step to the right, making a gap.
- `arr[j] = temp` drops the value into the gap.
- If the array is already sorted, the `while` loop never runs, so it takes only O(n).

**Trace** on `[12, 11, 13, 5, 6, 7, 15, 9]`:

| i | Inserting | Array after inserting |
|---|---|---|
| 1 | 11 | [**11, 12**, 13, 5, 6, 7, 15, 9] |
| 2 | 13 | [**11, 12, 13**, 5, 6, 7, 15, 9] (no move needed) |
| 3 | 5 | [**5, 11, 12, 13**, 6, 7, 15, 9] |
| 4 | 6 | [**5, 6, 11, 12, 13**, 7, 15, 9] |
| 5 | 7 | [**5, 6, 7, 11, 12, 13**, 15, 9] |
| 6 | 15 | [**5, 6, 7, 11, 12, 13, 15**, 9] (no move needed) |
| 7 | 9 | [**5, 6, 7, 9, 11, 12, 13, 15**] |

---

## 4. Linear Search
```java
public static int linearSearch(int[] list, int target) {
    for (int index = 0; index < list.length; index++) {
        if (list[index] == target) {
            return index;
        }
    }
    return -1;
}
```
**Idea:** check each element from the start. Return the index as soon as the value is found. If the loop finishes without finding it, return `-1` (an index that can never exist, so it means "not found").

Works on **any** array, sorted or not. Example: searching for `10` in `[26, 54, 16, 10, ...]` checks 26, 54, 16, then finds 10 at index **3**.

---

## 5. Binary Search
```java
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
```
**Idea:** the array **must be sorted**. Look at the middle element:
- equal → found
- the key is smaller → it can only be in the left half, so move `HI` to `mid - 1`
- the key is bigger → it can only be in the right half, so move `LI` to `mid + 1`

`LI` is the low index and `HI` the high index. When `LI > HI` the range is empty, so the value is not in the array.

**Trace:** searching for `55` in `[16, 18, 22, 25, 31, 35, 55, 62, 79, 98]`:

| Step | LI | HI | mid | list[mid] | Decision |
|---|---|---|---|---|---|
| 1 | 0 | 9 | 4 | 31 | 55 > 31 → go right |
| 2 | 5 | 9 | 7 | 62 | 55 < 62 → go left |
| 3 | 5 | 6 | 5 | 35 | 55 > 35 → go right |
| 4 | 6 | 6 | 6 | 55 | **found at index 6** |

Only 4 checks instead of 7 with linear search. With 1,000,000 elements, binary search needs about 20 checks; linear search may need 1,000,000.

---

## 6. Comparison
| | Bubble | Selection | Insertion | Linear | Binary |
|---|---|---|---|---|---|
| Worst case | O(n²) | O(n²) | O(n²) | O(n) | O(log n) |
| Best case | O(n²)* | O(n²) | O(n) | O(1) | O(1) |
| Needs sorted input | — | — | — | No | **Yes** |

\* This version has no early stop, so it always does every pass.
