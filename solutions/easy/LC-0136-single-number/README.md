# LeetCode 136. Single Number

- **LeetCode:** https://leetcode.com/problems/single-number/
- **Difficulty:** ![Easy](https://img.shields.io/badge/-Easy-brightgreen)
- **Topics:** Array, Bit Manipulation

## Approach

- XOR all the elements of the array:
  - x ^ x = 0, so equal elements cancel out.
  - x ^ 0 = x, so XOR with 0 leaves a number unchanged.
- since every element appears twice except one, all pairs cancel and the single number remains.

Note:<br>
XOR is commutative and associative, so the order of the elements doesn't matter and the pairs cancel even when they are not adjacent or sorted.

## Complexity

- **Time Complexity:** O(n), a single pass over the array, where n = nums.length.
- **Space Complexity:** O(1), only a fixed number of variables.

## Solution

```java
class Solution {
    public int singleNumber(int[] nums) {

        int result = 0;

        for (int num : nums) {
            result ^= num;
        }

        return result;
        
    }
}
```

[Raw .java file](./single-number.java)
