package com.aryan.twopointer;

public class TwoPointer {

    // Pair With Target Sum

    // Brute force approach
    // Since give an array. I find all possible pairs and check if their sum is equal to the target return pointers and if not return -1.
    public int[] pairTarget(int[] nums, int target) {
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] + nums[j] == target) {
                    return new int[] { i, j };
                }
            }
        }
        return new int[] { -1, -1 };
    }

    // Optimal solution
    // Since array is sorted. I use two pointer approach. One pointer starts from beginning and another from end. If sum is smaller than target, I move left pointer forward. If sum is larger than target, I move right pointer backward. This gives O(n) Time complexity.
    public int[] optimalPairTarget(int[] nums, int target) {

        int left = 0, right = nums.length - 1;
        while (left < right) {
            int sum = nums[left] + nums[right];

            if (sum == target)
                return new int[] { left, right };
            else if (sum > target)
                right--;
            else
                left++;
        }

        return new int[] { -1, -1 };
    }


    // Rearrange 0 and 1
    // I use two pointer here left and right and check if left has 1 and right has 0 then swap them and then put two checks if left pointer is in zero left++ and if right pointer is in 1 right--.
    public int[] rearrangeZeros (int[] nums) {
        int left = 0, right = nums.length - 1;

        while (left < right) {
            if(nums[left] == 1 && nums[right] == 0) {
                int temp = nums[left];
                nums[left] = nums[right];
                nums[right] = temp;
            }
            if(nums[left] == 0) left++;
            if(nums[right] == 1) right--;
        }
        return nums;
    }

    // Remove duplicates from sorted array
    // Since an array is sorted. Duplicates appear together. I use two pointer and maintain currentUnique at 0 and uniqueTracer starts from 1. uniqueTracer finds next unique number and currentUnique stores unique number.
    public int[] removeDuplicate (int[] nums) {
        int currentUnique = 0, uniqueTracer = 1;
        while (uniqueTracer < nums.length) {
            if(nums[uniqueTracer] != nums[currentUnique]) {
                nums[++currentUnique] = nums[uniqueTracer];
            }
            uniqueTracer++;
        }
        return nums;
    }

    // Squaring sorted array
    // The largest square can only come from either end of the sorted array. I compare both squares and place the larger one at the end of the result array, then move the corresponding pointer.
    public int[] squaringSortedArray (int[] nums) {
        int n = nums.length;

        int left = 0, right = n - 1;
        int[] result = new int[n];

        int highestIndex = n - 1;

        while (left <= right) {
            int leftSquare = nums[left] * nums[left];
            int rightSquare = nums[right] * nums[right];

            if (leftSquare < rightSquare) {
                result[highestIndex] = rightSquare;
                right--;
            } else {
                result[highestIndex] = leftSquare;
                left++;
            }

            highestIndex++;
        }

        return nums;
    }

}