# LeetCode 485. Max Consecutive Ones

- **LeetCode:** https://leetcode.com/problems/max-consecutive-ones/
- **Difficulty:** ![Easy](https://img.shields.io/badge/-Easy-brightgreen)
- **Topics:** Array

## Approach

- keep two counters: currCount (count of the current consecutive 1s) and maxCount (count of the max consecutive 1s so far), both initially 0.
- traverse the array:
  - if nums[i] == 1, increment currCount and update maxCount = max(maxCount, currCount) if currCount exceeds maxCount's current value.
  - otherwise (nums[i] == 0), reset currCount to 0.
- return maxCount.

## Complexity

- **Time Complexity:** O(n), a single pass over the array, where n = nums.length.
- **Space Complexity:** O(1), only a fixed number of variables.

## Solution

```java
class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {

        int maxCount = 0;
        int currCount = 0;

        for (int i = 0; i < nums.length; i++) {

            if (nums[i] == 1) {
                currCount++;
                maxCount = Math.max(maxCount, currCount);
            } else {
                currCount = 0;
            }
        }

        return maxCount;
    }
}
```

[Raw .java file](./max-consecutive-ones.java)
