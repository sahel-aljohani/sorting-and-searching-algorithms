**English** | [العربية](README.ar.md)

# Sorting and Searching Algorithms

![Java](https://img.shields.io/badge/Java-ED8B00?style=flat&logo=openjdk&logoColor=white)
![Algorithms](https://img.shields.io/badge/Topic-Algorithms-green?style=flat)

Java implementations of three classic sorting algorithms and two searching algorithms.

## Sorting — `SortingAlgorithms.java`
| Algorithm | Idea | Time complexity |
|---|---|---|
| Bubble Sort | Repeatedly swaps neighbouring elements that are in the wrong order | O(n²) |
| Selection Sort | Finds the smallest remaining element and moves it to the front | O(n²) |
| Insertion Sort | Inserts each element into its place in the sorted part | O(n²), O(n) if already sorted |

## Searching — `SearchAlgorithms.java`
| Algorithm | Idea | Time complexity |
|---|---|---|
| Linear Search | Checks every element one by one; works on any array | O(n) |
| Binary Search | Halves the search range each step; array must be sorted | O(log n) |

Both search methods return the index of the value, or `-1` if it is not found.

## Project structure
```
sorting-and-searching-algorithms/
├── src/
│   ├── SortingAlgorithms.java   # bubble, selection, insertion sort
│   └── SearchAlgorithms.java    # linear and binary search
└── docs/
    ├── WALKTHROUGH.md           # step-by-step explanation with traces
    └── WALKTHROUGH.ar.md
```

## How to run
```bash
javac src/*.java
java -cp src SortingAlgorithms
java -cp src SearchAlgorithms
```

## Example output
```
Bubble Sort
Before: [29, 10, 14, 37, 13, 25, 5, 31]
After:  [5, 10, 13, 14, 25, 29, 31, 37]

Selection Sort
Before: [64, 25, 12, 22, 11, 90, 33, 17]
After:  [11, 12, 17, 22, 25, 33, 64, 90]

Insertion Sort
Before: [12, 11, 13, 5, 6, 7, 15, 9]
After:  [5, 6, 7, 9, 11, 12, 13, 15]
```

**Searching** (linear search uses an unsorted array, binary search a sorted one):
```
Linear Search - enter a number: 10
Value 10 -> 3
Binary Search - enter a number: 55
Value 55 -> 6
```

## Code explanation
Each algorithm is explained step by step, with a trace on a real array, in **[docs/WALKTHROUGH.md](docs/WALKTHROUGH.md)**.

---
*University coursework — Information Systems, Taibah University.*
