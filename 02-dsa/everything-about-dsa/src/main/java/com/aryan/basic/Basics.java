package com.aryan.basic;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class Basics {

    // Day 1 Problems

    public boolean isPrime(int number) {
        if (number <= 1)
            return false;

        for (int i = 2; i * i <= number; i++) {
            if (number % i == 0) {
                return false;
            }
        }

        return true;
    }

    public int factorial(int number) {
        int fact = 1;

        while (number > 1) {
            fact *= number--;
        }
        return fact;
    }

    public int fibonacciNumber(int position) {

        if (position <= 1)
            return 0;
        if (position == 2)
            return 1;

        int first = 0;
        int second = 1;
        int fibNum = 0;

        for (int i = 0; i < position - 2; i++) {
            fibNum = first + second;
            first = second;
            second = fibNum;
        }

        return fibNum;

    }

    public int reverseNumber(int number) {
        int rev = 0;
        while (number > 0) {
            rev = (rev * 10) + (number % 10);
            number /= 10;
        }
        return rev;
    }

    public boolean isPalindrome(int number) {
        int rev = 0;
        int original = number;
        while (number > 0) {
            rev = (rev * 10) + (number % 10);
            number /= 10;
        }
        return original == rev;
    }

    // Day 2 problems

    private int digitMultiplier(int digit, int digitCount) {
        int multiplier = 1;
        for (int i = 0; i < digitCount; i++) {
            multiplier *= digit;
        }
        return multiplier;
    }

    public boolean armstrong(int number, int digitCount) {
        int sum = 0;
        int original = number;

        while (number > 0) {
            int lastDigit = number % 10;
            sum += digitMultiplier(lastDigit, digitCount);
            number /= 10;
        }
        return original == sum;
    }

    public int gcd(int largest, int larger) { // Euclid algorithms - says divide the largest with larger and and find
                                              // the reminder, in next pass larger would be the remainder and largest
                                              // would be the previous larger and do the same thing when you get
                                              // remainder 0 and then return largest.

        while (larger > 0) {
            int temp = larger;
            larger = largest % larger;
            largest = temp;
        }
        return largest;
    }

    public int lcm(int largest, int larger) {

        return (larger + largest) / gcd(largest, larger);
    }

    public int digitSum(int number) {
        int sum = 0;
        while (number > 0) {
            sum += number % 10;
            number /= 10;
        }
        return sum;
    }

    // Day 3 Problems

    public void maxAndMinElement(int[] arr) {
        int min = arr[0];
        int max = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (min > arr[i]) {
                min = arr[i];
            }
            if (max < arr[i]) {
                max = arr[i];
            }
        }
        System.out.println("Max " + max + " Min " + min);
    }

    public int secondLargest(int[] arr) {
        int largest = Math.max(arr[0], arr[1]);
        int larger = Math.min(arr[0], arr[1]);

        for (int i : arr) {
            if (i > largest) {
                larger = largest;
                largest = i;
            } else if (i < largest && i > larger) {
                larger = i;
            }
        }

        return larger;
    }

    public void reverseArray(int[] arr) {
        int start = 0;
        int end = arr.length - 1;

        while (start < end) {
            int temp = arr[end];
            arr[end--] = arr[start];
            arr[start++] = temp;
        }

        System.out.println(Arrays.toString(arr));
    }

    public int[] removeDuplicate(int[] arr) {
        int uni = 0;
        int tracer = 1;

        while (tracer < arr.length) {
            if (arr[tracer] != arr[uni]) {
                arr[++uni] = arr[tracer++];
            } else {
                tracer++;
            }
        }
        return arr;
    }

    public int[] moveZeroes(int[] arr) {
        int zeroTracer = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != 0) {
                int temp = arr[zeroTracer];
                arr[zeroTracer++] = arr[i];
                arr[i] = temp;
            }
        }
        return arr;
    }

    // Day 4

    public void rotateArray(int[] arr, int rotate) {

        int n = arr.length;
        for (int i = 0; i < rotate; i++) {

            int lastValue = arr[n - 1];

            for (int j = n - 1; j > 0; j--) {
                arr[j] = arr[j - 1];
            }
            arr[0] = lastValue;
        }
    }

    // rotate array efficinet approach
    private void reverseArr (int[] arr, int start, int end) {
        while (start < end) {
            int temp = arr[start];
            arr[start++] = arr[end];
            arr[end--] = temp;
        }
    }

    public void rotateArrayEfficientWay(int[] arr, int rotate) {
         reverseArr(arr, 0, arr.length - 1);
         reverseArr(arr, 0, rotate - 1);
         reverseArr(arr, rotate, arr.length - 1);
    }


    public int findMissingNumber (int[] arr) {
        int n = arr.length;
        int expectedSum = (n * (n + 1)) / 2;

        int actualSum = 0;
        for (int i : arr) {
            actualSum += arr[i];
        }

        return expectedSum - actualSum;
    }

    public String reverseString (String str) {
        return new StringBuilder(str).reverse().toString();
    }

    public boolean anagramString (String s1, String s2) {
        char[] c1 = s1.toCharArray();
        char[] c2 = s2.toCharArray();

        Arrays.sort(c1);
        Arrays.sort(c2);

        return Arrays.equals(c1, c2);   
    }

    // Day 5
    public void frequencyCount (int[] arr) {
        Map<Integer, Integer> map = new HashMap<>();

        for (int i : arr) {
            map.put(i, map.getOrDefault(i, 0) + 1);
        }

        for (Map.Entry<Integer, Integer> m : map.entrySet()) {
            System.out.println(m.getKey() + " and " + m.getValue());
        }
    }

    public int[] twoSumApproachOne (int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr.length; j++) {
                if(arr[i] + arr[j] == target) {
                    return new int[] {i, j};
                }
            }
        }

        return new int[] {-1, -1};
    }

    public int[] twoSumApproachTwo (int[] arr, int target) {

        Map<Integer, Integer> map = new HashMap<>();        

        for (int i = 0; i < arr.length; i++) {
            int complement = target - arr[i];

            if(map.containsKey(complement)) {
                return new int[] {i, map.get(complement)};
            } else {
                map.put(null, null);
            }
        }

        return new int[] {-1, -1};
    }

    

}
