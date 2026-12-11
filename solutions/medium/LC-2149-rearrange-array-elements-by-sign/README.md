# LeetCode 2149. Rearrange Array Elements by Sign

- **LeetCode:** https://leetcode.com/problems/rearrange-array-elements-by-sign/
- **Difficulty:** ![Medium](https://img.shields.io/badge/-Medium-yellow)
- **Topics:** Array, Two Pointers, Simulation

## Approach

- create a result array of size n, where n = nums.length.
- use two pointers into the result array:
  - posIndex: next free even index (0, 2, 4, ...) for positive elements, starting at 0.
  - negIndex: next free odd index (1, 3, 5, ...) for negative elements, starting at 1.
- traverse nums array:
  - if the element is positive, place it at posIndex and increment posIndex by 2.
  - otherwise (negative), place it at negIndex and increment negIndex by 2.
- Return the result array.

Note:<br>
Relies on the constraints: n is even, nums has exactly n / 2 positive and n / 2 negative elements, and nums[i] != 0. These keep both pointers within bounds.

## Complexity

- **Time Complexity:** O(n), a single pass over the array, where n = nums.length.
- **Space Complexity:** O(n) for the result array; O(1) auxiliary for a fixed number of variables.

## Solution

```java
class Solution {
    public int[] rearrangeArray(int[] nums) {

        int[] result = new int[nums.length];

        int posIndex = 0;
        int negIndex = 1;

        for (int num : nums) {
            if (num > 0) {
                result[posIndex] = num;
                posIndex += 2;
            } else {
                result[negIndex] = num;
                negIndex += 2;
            }
        }

        return result;
    }
}
```

[Raw .java file](./rearrange-array-elements-by-sign.java)
