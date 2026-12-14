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

---
---
---
---
---
---
---
---
---
---
---
---
---
---
---
---
---
---
---
---
---
---
---
---
---
---
---
---
---
---
---
---
# TWO POINTER RELATED PROBLEMS SOLUTIONS GIVEN BELOW


# TWO POINTERS

## 167. Two Sum II — Input Array Is Sorted

**Problem:** Find two numbers in a sorted array whose sum equals the target. Return their 1-based indices.

**Pattern:** Two Pointers — Opposite Direction

**Trigger:** Sorted array + pair sum + pointer movement based on sum.

**Core Intuition:**
- `left = 0`, `right = n - 1`
- Sum < target → `left++`
- Sum > target → `right--`
- Sum == target → answer found.

**Key Observation:** Sorted order allows us to eliminate candidates without checking every pair.

**Complexity:**
- Time: O(n)
- Space: O(1)

**My Mistake / Learning:** Don't use nested loops when sorted order allows pointer elimination.

---

## GFG. Segregate 0s and 1s

**Problem:** Rearrange an array of 0s and 1s in-place, placing all 0s before 1s.

**Pattern:** Two Pointers — Opposite Direction

**Trigger:** Binary array + in-place rearrangement + misplaced elements can be swapped.

**Core Intuition:**
- `left` starts at the beginning, `right` at the end.
- `arr[left] == 0` → `left++`
- `arr[right] == 1` → `right--`
- Otherwise → swap and move both pointers.

**Key Observation:** Swapping a misplaced 1 with a misplaced 0 fixes both elements.

**Complexity:**
- Time: O(n)
- Space: O(1)

**My Mistake / Learning:** Check whether elements are already correctly placed before swapping.

---

## 26. Remove Duplicates from Sorted Array

**Problem:** Remove duplicates in-place from a sorted array, maintain relative order, and return the number of unique elements.

**Pattern:** Two Pointers — Same Direction

**Trigger:** Sorted array + remove duplicates in-place + maintain order.

**Core Intuition:**
- `currentUnique` tracks the last unique element.
- `scanner` searches for the next unique element.
- If different → move `currentUnique` forward and overwrite.
- Return `currentUnique + 1`.

**Key Observation:** Sorted order makes duplicates adjacent, so comparing with the last unique element is sufficient.

**Complexity:**
- Time: O(n)
- Space: O(1)

**My Mistake / Learning:** Don't swap or use opposite-direction pointers. Overwrite duplicates with the next unique element.

---

## 977. Squares of a Sorted Array

**Problem:** Return the squares of a sorted array in non-decreasing order.

**Pattern:** Two Pointers — Opposite Direction

**Trigger:** Sorted array + squaring may change order because of negative numbers.

**Core Intuition:**
- `left = 0`, `right = n - 1`
- Compare absolute values.
- Place the larger square at the end of the result.
- Move the corresponding pointer.
- Fill the result from right to left.

**Key Observation:** The largest square must come from either the most negative or the most positive remaining element.

**Complexity:**
- Time: O(n)
- Space: O(n)

**My Mistake / Learning:** Don't square elements and assume the original sorted order will remain unchanged.

---

## 15. 3Sum

**Problem:** Find all unique triplets whose sum equals 0.

**Pattern:** Sorting + Two Pointers

**Trigger:** Triplet sum + unique combinations.

**Core Intuition:**
- Sort the array.
- Fix `i`, set `left = i + 1`, `right = n - 1`.
- Sum == 0 → add triplet, move both pointers, skip duplicates.
- Sum > 0 → `right--`.
- Sum < 0 → `left++`.

**Key Observation:** Sorting allows us to find triplets efficiently and skip duplicates.

**Complexity:**
- Time: O(n²)
- Space: O(1) auxiliary space (excluding output).

**My Mistake / Learning:** Sort first, skip duplicate values, and move both pointers after finding a valid triplet.


---

## 16. 3Sum Closest

**Problem:** Find the triplet sum closest to the target.

**Pattern:** Sorting + Two Pointers

**Trigger:** Triplet sum + closest target.

**Core Intuition:**
- Sort the array and initialize `closestSum`.
- Fix `i`, set `left = i + 1`, `right = n - 1`.
- Update `closestSum` if current sum is closer.
- Sum == target → return sum.
- Sum > target → `right--`.
- Sum < target → `left++`.

**Key Observation:** Sorting allows us to move pointers based on whether the sum is greater or smaller than the target.

**Complexity:**
- Time: O(n²)
- Space: O(1) auxiliary space.

**My Mistake / Learning:** Compare absolute differences, not signed differences. Skip duplicate values only if needed; unlike 3Sum, duplicate triplets are not the main concern.


---

## GFG. Triplets with Smaller Sum

**Problem:** Count triplets whose sum is smaller than the given target.

**Pattern:** Sorting + Two Pointers

**Trigger:** Triplet sum + count combinations smaller than target.

**Core Intuition:**
- Sort the array.
- Fix `i`, set `left = i + 1`, `right = n - 1`.
- Sum < target → add `right - left` to count, then `left++`.
- Sum >= target → `right--`.

**Key Observation:** If `arr[i] + arr[left] + arr[right] < target`, all elements between `left` and `right` form valid triplets with `i` and `left`.

**Complexity:**
- Time: O(n²)
- Space: O(1) auxiliary space.

**My Mistake / Learning:** When the sum is smaller than target, count all valid pairs using `right - left` instead of checking each pair individually.


---

## 713. Subarray Product Less Than K

**Problem:** Count contiguous subarrays whose product is strictly less than `k`.

**Pattern:** Sliding Window + Two Pointers

**Trigger:** Count valid contiguous subarrays using a running product.

**Core Intuition:**
- Initialize `left = 0`, `product = 1`, `count = 0`.
- Multiply `product` by `nums[right]`.
- While `product >= k` → divide by `nums[left]` and `left++`.
- Add `right - left + 1` to count.

**Key Observation:** Every subarray ending at `right` within the valid window is valid, giving `right - left + 1` subarrays.

**Complexity:**
- Time: O(n)
- Space: O(1)

**My Mistake / Learning:** If `k <= 1`, return `0` (assuming all elements are positive).

--- 

## 75. Sort Colors

**Problem:** Sort an array of 0s, 1s, and 2s in-place.

**Pattern:** Three Pointers — Dutch National Flag

**Trigger:** Three distinct values + in-place sorting in one pass.

**Core Intuition:**
- Initialize `left = 0`, `mid = 0`, `right = n - 1`.
- `nums[mid] == 0` → swap with left; `left++`, `mid++`.
- `nums[mid] == 1` → `mid++`.
- `nums[mid] == 2` → swap with right; `right--` only.

**Key Observation:** Left region contains 0s, middle region contains 1s, and right region contains 2s. After swapping with right, recheck mid because the incoming value is unknown.

**Complexity:**
- Time: O(n)
- Space: O(1)

**My Mistake / Learning:** After swapping 0 with left, increment both pointers because the incoming value is already processed (1). After swapping 2 with right, don't increment mid because the incoming value is unknown.


--- 

## 18. 4Sum

**Problem:** Find all unique quadruplets whose sum equals the target.

**Pattern:** Sorting + Two Pointers (Fix two elements, then apply 2Sum).

**Trigger:** Four elements sum + unique combinations.

**Core Intuition:**
- Sort the array.
- Fix `i` and `j` using nested loops.
- Set `left = j + 1` and `right = n - 1`.
- Calculate the sum of all four elements using `long`.
- Sum == target → add quadruplet, move both pointers, skip duplicates.
- Sum < target → `left++`.
- Sum > target → `right--`.

**Key Observation:** Sorting allows efficient pointer movement and duplicate skipping.

**Complexity:**
- Time: O(n³)
- Space: O(1) auxiliary space (excluding sorting and output).

**My Mistake / Learning:** Use `long` for the sum to prevent integer overflow. Skip duplicates for both fixed elements and pointer values.


--- 

## 844. Backspace String Compare

**Problem:** Return `true` if two strings are equal after processing backspaces (`#`).

**Pattern:** Stack (Extra Space).

**Trigger:** String comparison + backspace character + previous character deletion.

**Core Intuition:**
- Create a stack for each string.
- Traverse each character.
- If character is `#`, pop from the stack if it is not empty.
- Otherwise, push the character.
- Compare both stacks.

**Key Observation:** A backspace removes the most recently added character. Stack follows LIFO, making it suitable.

**Complexity:**
- Time: O(n + m)
- Space: O(n + m)

**My Mistake / Learning:** Always check whether the stack is empty before popping. Consecutive backspaces should not cause errors.


--- 
## 581. Shortest Unsorted Continuous Subarray

**Problem:** Find the shortest continuous subarray that needs to be sorted so the entire array becomes sorted.

**Pattern:** Two Pointers (Boundary Expansion).

**Trigger:** Find the minimum continuous range containing all misplaced elements.

**Core Intuition:**
- Move `low` from left to right until the first element that breaks ascending order.
- Move `high` from right to left until the first element that breaks ascending order.
- Find the minimum (`min`) and maximum (`max`) values within this unsorted range.
- Expand `low` leftward while `arr[low - 1] > min`.
- Expand `high` rightward while `arr[high + 1] < max`.
- Return `high - low + 1`.

**Key Observation:** The initial boundaries identify the unsorted region, but some elements outside it may also be misplaced. The minimum and maximum values help expand the boundaries to include all such elements.

**Complexity:**
- Time: O(n)
- Space: O(1)

**My Mistake / Learning:** Finding the initial unsorted boundaries is not enough. Always calculate the range's minimum and maximum, then expand both boundaries to include every misplaced element.