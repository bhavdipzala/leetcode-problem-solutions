# LeetCode 283. Move Zeroes

- **LeetCode:** https://leetcode.com/problems/move-zeroes/
- **Difficulty:** ![Easy](https://img.shields.io/badge/-Easy-brightgreen)
- **Topics:** Array, Two Pointers

## Approach

- use two pointers:
  - firstZero: tracks the index of the first zero in the trailing block of zeros.
  - i: traverses and scans the elements after it.
- find the first zero. If there is none, return, as nothing needs to move.
- for each i after the first zero:
  - if nums[i] is non-zero, move it to nums[firstZero], set nums[i] = 0 and increment firstZero.
- invariant: nums[firstZero...i - 1] are all zeros, so firstZero + 1 is
  the next zero after a move.
- non-zero elements are moved in scan order, so their relative order is preserved.

## Complexity

- **Time Complexity:** O(n), where n = nums.length. The first loop traverses indices up to the first zero and the second traverses the rest, so the two loops together traverse at most n elements.
- **Space Complexity:** O(1), the array is modified in place with a fixed number of variables.

## Solution

```java
class Solution {
    public void moveZeroes(int[] nums) {

        int firstZero = -1;

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 0) {
                firstZero = i;
                break;
            }
        }

        if (firstZero == -1)
            return;

        for (int i = firstZero + 1; i < nums.length; i++) {

            if (nums[i] != 0) {
                nums[firstZero] = nums[i];
                nums[i] = 0;

                firstZero++;
            }
        }

    }
}
```

[Raw .java file](./move-zeroes.java)
