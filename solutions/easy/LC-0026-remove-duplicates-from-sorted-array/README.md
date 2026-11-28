# LeetCode 26. Remove Duplicates from Sorted Array

- **LeetCode:** https://leetcode.com/problems/remove-duplicates-from-sorted-array/
- **Difficulty:** ![Easy](https://img.shields.io/badge/-Easy-brightgreen)
- **Topics:** Array, Two Pointers

## Approach

- use two pointers:
  - lastUniqueIndex: tracks the index of the last unique element placed.
  - i: traverses the array to find the next unique element.
- since the array is sorted, duplicate elements are consecutive.
- the first element is always unique, so start with lastUniqueIndex = 0 and i = 1.
- if nums[i] differs from nums[lastUniqueIndex]:
  - Increment lastUniqueIndex.
  - copy nums[i] to nums[lastUniqueIndex].
- return lastUniqueIndex + 1, the number of unique elements.

Note: an empty array check (if (nums.length == 0) return 0) would be required if empty arrays were allowed (nums.length >= 0). Its unnecessary here because the problem guarantees nums.length >= 1.

## Complexity

- **Time Complexity:** O(N), a single pass over the array, N = nums.length.
- **Space Complexity:** O(1), only a fixed number of variables, array is modified in place

## Solution

```java
class Solution {
    public int removeDuplicates(int[] nums) {

        int lastUniqueIndex = 0;
        for (int i = 1; i < nums.length; i++){

            if (nums[i] != nums[lastUniqueIndex]){
                lastUniqueIndex++;
                nums[lastUniqueIndex] = nums[i];
            }
        }

        return lastUniqueIndex + 1;
    }
}
```

[Raw .java file](./remove-duplicates-from-sorted-array.java)
