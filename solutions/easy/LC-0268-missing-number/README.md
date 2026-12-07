# LeetCode 268. Missing Number

- **LeetCode:** https://leetcode.com/problems/missing-number/
- **Difficulty:** ![Easy](https://img.shields.io/badge/-Easy-brightgreen)
- **Topics:** Array, Hash Table, Math, Binary Search, Bit Manipulation, Sorting

## Approach

- find the expected sum of numbers 0 to n using the formula n * (n + 1) / 2, where n = nums.length.
- find the actual sum of all elements in the array.
- the difference (expected - actual) is the missing number.

Overflow handling:<br>
under the given constraint n <= 10^4, both n * (n + 1) fit in int.

## Complexity

- **Time Complexity:** O(n), a single pass to sum the array.
- **Space Complexity:** O(1), only a fixed number of variables.

## Solution

```java
class Solution {
    public int missingNumber(int[] nums) {

        int n = nums.length;
        int sumOfN = n * (n + 1) / 2;

        int sumOfArray = 0;
        for (int i = 0; i < n; i++) {
            sumOfArray += + nums[i];
        }

        return sumOfN - sumOfArray;
        
    }
}
```

[Raw .java file](./missing-number.java)
