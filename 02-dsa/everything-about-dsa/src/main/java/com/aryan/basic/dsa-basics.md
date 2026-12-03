# Numbers: Prime, Factorial, Fibonacci (iterative), Reverse Number, Palindrome Number

### Prime Numbers
> Prime number is a positive number greater than 1 and divisible by only with 1 and itself. If number has any other factor, then it is not a prime number.

- While checking why we traverse till root n
- If factor exists after root n, then another factor must exists before root n

### Factorial
> Factorial of a number is a product of all positive integers from 1 to n. It is represented by n!

### Fibonacci series
> Fibonacci series is a sequence where each number is obtained by the previous two numbers. This series usually starts with 0 and 1.

#### Why iterative over recursive ?
Iterative solution is better, because it uses constant space o(1), while recursive solution consumes extra stack memory O(n).


### Reverse Number

- last digit = n % 10
- remove last digit = n / 10
- build new digit rev = rev x 10 + last digit

### Palindrome Number
> A palindrome number is a number that reads the same from left to right and right to left.

# Armstrong, GCD/LCM, digit sum; pyramid and diamond patterns

### Armstrong Number
> An armstrong number is a number whose sum of each digits raised to the power of total digits is equal to the original number.


### GCD (Greatest Common Divisor)
> The largest number that divides both number without leaving remainder. The most efficiet way to solve GCD is Euclid's algorithm where we repeatedly replace the larger number by the remainder until the remainder becomes 0.


### LCM (Lowest Common Factor)
> LCM is lowest common multiple that divides by the both numbers completely without leaving any remainder. The efficient way to find LCM is only using it's formula LCM = (a x b) / GCD.

### Digit Sum
> To find digit sum, I repeatedly extract last digit using modulo operator, then add to sum variable finally remove the digit using integer division.

# Arrays: Max/Min, Second Largest, Reverse, Remove Duplicates (sorted), Move Zeros

### Find Maximum and Minimum elelments
> An array contains multiple values. To find the maximum or minimum we traverse an array once and keep updating our answer whenever we find a smaller or larger value.

- Since every element must be checked atleast once. O(n) is the optimal solution. We use constant extra space.

### Second largest number
> Instead of sorting the elements and taking the second largest number. I maintain largest and second largest during traversal. This reduces time complexity from O (n log n) to O (n).

#### Why not sort ?
Sorting takes O (n log n) time, while a single traverse solves it in O (n).

### Reverse an Array
> I use two pointer approach. first stays in the beginning and second stays at the end. I swap the elements until they meet.

### Remove duplicates from sorted array
> Since an array is sorted, duplicates are adjacent. I use two pointer where one tracks unique element and other scans an array.

#### Can we do this for unsorted array ?
Yes, using hashset, but extra space will be required.

### Move zeros to end
> I maintain a pointer indicating where non zero element should be placed. Whenever I find a non-zero element. I swap it into that position.

# Rotate Array, Find Missing Number; Strings: Reverse, Palindrome, Character Frequency, Anagram

### Rotate array
> Array rotations means moving all elements of an array left to right by a specific number of positions while maintaining their order.

**Efficient approach (Reversal algorithm)**
- Reverse entire array
- Reverse first K elements
- Reverse remaining elements

### Find missing number
> We calculate the expected sum by using the formula n(n + 1)/2 and substract the actual array sum. The remaining value is the missing number.

### Reverse String
> String reversal means creating a new string with characters arranged in the opposite order.

### Palindrome String
> Palindrome string remains the same after reversing.

### Character Frequency
> Hashmap stores characters as keys and frequencies as their values.

### Anagram
> Two strings are anagram when they have same characters in a same frequency but possible in a different order.


**Approach**
- Convert both strings into character arrays
- Sort them
- compare

# Frequency Count with HashMap, Two Sum (brute force then HashMap), Contains Duplicate, Maximum Subarray (brute force). 1h: notes and error log

### What is Frequency count ?
> It is used to calculate how many times an element appears in a collection. Hashmap is commonly used becaused it stores elements in key value-value pairs where key is the element and value is the frequency count.

### Two sum (brute force)
**Approach 1**
> In bruteforce we check all the possible pairs and if its sum is equal to the target we return their indices.

**Approach 2**
> We use a HashMap to store previous numbers and their indices. For every number, we calculate the complement as target minus current number. If the complement already exists in the HashMap, we have found the solution. This reduces time complexity from O(n²) to O(n).

### Contains Duplicate

**Approach 1**
> For every element of the collection check duplicate is in collection if yes return true other wise false.

**Approach 2**
> In this approach we use hashset we traverse the collection and put every current element in hashset finally we compare the size of hashset and collection if both are matching means there were no duplicates if they match means duplicate is available. or while putting elements we can also check is that element exists in the hashset or not.

### Maximum subarray (brute force)
> In brute force we calculate all the possible subarrays and and find their sum and compare with existing sum if new sum is big then update the previous sum. Subarray means continuous element of an array.