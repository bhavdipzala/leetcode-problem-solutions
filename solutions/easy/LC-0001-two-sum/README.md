# LeetCode 1. Two Sum

- **LeetCode:** https://leetcode.com/problems/two-sum/
- **Difficulty:** ![Easy](https://img.shields.io/badge/-Easy-brightgreen)
- **Topics:** Array, Hash Table

## Approach

- use a HashMap that stores and maps array elements (keys) to its indices (values).
- traverse the array:
  - calculate the complement element (target - current element).
  - if the map contains the complement, return its stored index and the current element's index.
  - otherwise, store the current element and its index in the map for later lookups.
- return an empty array as a fallback.

Note:<br>
Check whether the complement exists before inserting the current element into the map to ensures that the same element cannot be paired with itself. Otherwise, an additional index check (`if (valueIndex.containsKey(complement) && valueIndex.get(complement) != i){...}`) would be required to ensure that the complement's index differs from the current index.

Overflow handling:<br>
Under the given constraints, target - nums[i] lies within [-2 * 10^9, 2 * 10^9], which fits in int.

## Complexity

- **Time Complexity:** O(n) on average, a single pass over the array with average O(1) HashMap operations, where n = nums.length.
- **Space Complexity:** O(n), the HashMap can store up to n entries.

## Solution

```java
class Solution {
    public int[] twoSum(int[] nums, int target) {
        
        Map<Integer, Integer> valueIndex = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            
            if (valueIndex.containsKey(complement)) {
                return new int[]{valueIndex.get(complement), i};
            }
            
            valueIndex.put(nums[i], i);
        }

        return new int[0];
    }
}
```

[Raw .java file](./two-sum.java)
