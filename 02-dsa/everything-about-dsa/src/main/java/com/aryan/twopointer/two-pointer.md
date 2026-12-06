# TWO POINTERS

## 1. What Is the Two Pointers Technique?

Two Pointers is an algorithmic technique where we use two indices or references to traverse a data structure, such as an array, string, or linked list.

Instead of checking every possible combination, we move the pointers strategically to eliminate unnecessary comparisons or reduce the amount of work.

The key idea is not simply using two variables. It is using their positions and movement to solve the problem more efficiently.

## 2. When to Use Two Pointers

Look for these problem characteristics:

- **Pair or triplet problems:** Find elements that satisfy a specific condition, such as a target sum.
- **Sorted arrays:** Use the order of elements to decide which pointer to move.
- **In-place operations:** Remove duplicates, rearrange elements, or modify an array without using extra space.
- **Comparing elements from opposite ends:** Check palindromes, reverse arrays, or compare characters.
- **Linked list problems:** Detect cycles or find the middle node.
- **Merging sequences:** Combine two sorted arrays or linked lists.

## 3. Types of Two Pointers

### A. Opposite Direction Pointers

Start one pointer at the beginning and the other at the end.

```text
left = 0
right = n - 1
```

Move the pointers toward each other based on the problem's conditions.

**Common use cases:**
- Two Sum II (sorted array)
- Valid Palindrome
- Container With Most Water
- Reversing an array

### B. Same Direction Pointers

Both pointers move from left to right, but at different speeds or for different purposes.

```text
slow = 0
fast = 0
```

One pointer may track the position where the next valid element should be placed, while the other explores the array.

**Common use cases:**
- Remove Duplicates from Sorted Array
- Remove Element
- Move Zeroes
- Linked List Cycle Detection (fast and slow pointers)

### C. Two Pointers on Two Sequences

Each pointer belongs to a different array, string, or linked list.

```text
i = 0
j = 0
```

Move one or both pointers depending on the comparison between the current elements.

**Common use cases:**
- Merge Two Sorted Arrays
- Merge Two Sorted Lists
- Comparing two strings
- Finding common elements in sorted arrays

## 4. Important Observation

**Two Pointers does not require a sorted array.**

Sorting is particularly useful when the algorithm relies on the relationship between element values and pointer movement.

However, Two Pointers can also work on unsorted arrays, strings, and linked lists when the problem provides another useful property.

For example:
- A sorted array allows us to solve certain pair-sum problems in O(n).
- A string can be checked for a palindrome by comparing characters from both ends.
- A linked list can be checked for a cycle using fast and slow pointers.

## 5. Pattern Recognition

Before applying Two Pointers, ask yourself:

1. Can I solve this problem by tracking two positions?
2. What does each pointer represent?
3. What condition tells me which pointer to move?
4. Does moving a pointer eliminate unnecessary work?
5. Can I prove that moving the pointer will not skip a valid answer?

If these questions have clear answers, Two Pointers may be a suitable approach.

## 6. Complexity

The complexity depends on the problem and how the pointers move.

- **Time:** Often O(n) when each pointer traverses the input at most once.
- **Space:** Often O(1) when only a constant number of pointers and variables are used.

If sorting is required first, the total time complexity may be O(n log n).

## Key Takeaway

> Two Pointers is not about having two variables. It is about using two positions strategically to eliminate unnecessary work.

```


```

# TWO POINTER RELATED PROBLEMS SOLUTIONS GIVEN BELOW



## 167. Two Sum II — Input Array Is Sorted

**Problem:** Find two numbers in a sorted array whose sum equals the target. Return their 1-based indices.

**Pattern:** Two Pointers

**When to Use:**
- The array is sorted.
- We need to find a pair with a specific sum.
- Pointer movement can be determined by comparing the current sum with the target.

### Core Intuition

Place one pointer at the beginning and another at the end of the array.

- If `sum < target` → move `left` forward.
- If `sum > target` → move `right` backward.
- If `sum == target` → we have found the answer.

### Key Observation

Because the array is sorted:

- Moving `left` forward increases the sum.
- Moving `right` backward decreases the sum.

This allows us to eliminate unnecessary candidates without checking every possible pair.

### Complexity

| Complexity | Cost |
|---|---|
| Time | O(n) |
| Space | O(1) |

### Mistake / Learning

> Don't use nested loops when the sorted order allows pointer elimination.

**Takeaway:** Before using brute force, check whether the input's properties allow you to eliminate candidates efficiently.

```
-------------------------------------------------------------------------------------------

```

## GFG: Segregate 0s and 1s

**Problem:** Given an array consisting of only 0s and 1s, rearrange it in-place so that all 0s appear on the left side and all 1s appear on the right side.

**Pattern:** Two Pointers — Opposite Direction

### When to Use

- The array needs to be rearranged.
- The operation must be performed in-place.
- The array contains only two possible values.
- We can identify elements that are already on the correct side.

### Core Intuition

Use two pointers:

- `left` starts at the beginning of the array.
- `right` starts at the end of the array.

The goal is to place 0s on the left and 1s on the right.

**Pointer Movement:**

- If `arr[left] == 0` → the element is already on the correct side, so move `left` forward.
- If `arr[right] == 1` → the element is already on the correct side, so move `right` backward.
- If `arr[left] == 1` and `arr[right] == 0` → both elements are on the wrong sides, so swap them and move both pointers.

Continue until `left >= right`.

### Key Observation

Because the array contains only 0s and 1s, every element is either on the correct side or can be placed on the correct side by swapping.

- Moving `left` forward means we have confirmed that the current element is a 0 and is already correctly positioned.
- Moving `right` backward means we have confirmed that the current element is a 1 and is already correctly positioned.
- Swapping a 1 on the left with a 0 on the right fixes two misplaced elements at once.

This allows us to rearrange the array without using extra space.

### Algorithm

1. Initialize `left = 0` and `right = n - 1`.
2. While `left < right`:
   - If `arr[left] == 0`, increment `left`.
   - Else if `arr[right] == 1`, decrement `right`.
   - Else swap `arr[left]` and `arr[right]`, then move both pointers.
3. Return the modified array.

### Complexity

| Complexity | Cost |
|---|---|
| Time | O(n) |
| Space | O(1) |

### Mistake / Learning

> When using two pointers, check whether each element is already on the correct side before swapping.

### Takeaway

When an array contains only two values and needs to be rearranged in-place, consider whether two pointers can identify correctly placed elements and swap the misplaced ones.


```
-------------------------------------------------------------------------------------------

```
## 26. Remove Duplicates from Sorted Array

**Problem:** Given a sorted array, remove duplicate elements in-place and return the number of unique elements. The relative order of the unique elements must be maintained.

**Pattern:** Two Pointers — Same Direction (Slow and Fast)

### When to Use

- The array is sorted.
- Duplicate elements are adjacent.
- We need to remove duplicates while maintaining the relative order.
- The operation must be performed in-place with O(1) extra space.

### Core Intuition

Use two pointers:

- `currentUnique` tracks the position of the last unique element.
- `scannerOfNewElement` scans the array to find new unique elements.

The goal is to maintain all unique elements at the beginning of the array.

**Pointer Movement:**

- If `arr[scannerOfNewElement] == arr[currentUnique]` → the element is a duplicate, so move the scanner forward.
- If `arr[scannerOfNewElement] != arr[currentUnique]` → we have found a new unique element.
  - Move `currentUnique` forward.
  - Place the new unique element at `arr[currentUnique]`.
  - Move the scanner forward.

Continue until the scanner reaches the end of the array.

### Key Observation

Because the array is sorted, all duplicate occurrences of an element are adjacent.

Therefore, we only need to compare the current element with the last unique element.

- `currentUnique` separates the unique elements from the remaining elements.
- `scannerOfNewElement` searches for the next unique element.
- When a new unique element is found, we place it immediately after the previous unique element.

This allows us to remove duplicates without creating another array.

### Example

**Input:**

```text
[1, 1, 2, 2, 3]
```

| Step | currentUnique | scannerOfNewElement | Action |
|---|---:|---:|---|
| 1 | 0 | 1 | Duplicate 1, skip |
| 2 | 0 | 2 | New unique 2, place at index 1 |
| 3 | 1 | 3 | Duplicate 2, skip |
| 4 | 1 | 4 | New unique 3, place at index 2 |

**Array after processing:**

```text
[1, 2, 3, 2, 3]
```

**Return:** `3`

The first three elements contain the unique values. The remaining elements do not matter.

### Algorithm

1. If the array is empty, return 0.
2. Initialize `currentUnique = 0`.
3. Initialize `scannerOfNewElement = 1`.
4. While the scanner is less than the array length:
   - If the current element is different from the last unique element:
     - Increment `currentUnique`.
     - Copy the current element to `arr[currentUnique]`.
   - Move the scanner forward.
5. Return `currentUnique + 1`.

### Complexity

| Complexity | Cost |
|---|---|
| Time | O(n) |
| Space | O(1) |

### Mistake / Learning

> Do not use opposite-direction pointers or swapping for this problem. Since the array is sorted, duplicates are adjacent, and we only need to overwrite them with new unique elements.

### Takeaway

When removing duplicates from a sorted array in-place, use a slow pointer to track the position of the last unique element and a fast pointer to find the next unique element.



```
-------------------------------------------------------------------------------------------

```



