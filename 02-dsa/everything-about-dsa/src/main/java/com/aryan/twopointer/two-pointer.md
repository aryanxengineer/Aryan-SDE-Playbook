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


