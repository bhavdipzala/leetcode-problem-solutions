# LeetCode 169. Majority Element

- **LeetCode:** https://leetcode.com/problems/majority-element/
- **Difficulty:** ![Easy](https://img.shields.io/badge/-Easy-brightgreen)
- **Topics:** Array, Hash Table, Divide and Conquer, Sorting, Counting, Boyer–Moore Majority Vote Algorithm

## Approach

- use the Boyer-Moore Majority Vote Algorithm:
  - initialise candidate and votes to 0.
  - traverse the array:
    - if votes == 0, take the current element as the new candidate.
    - if the current element equals candidate, increment votes, otherwise, decrement votes.
- return candidate.

Why it works:<br>
Each decrement cancels one occurrence of the candidate against one different element. The majority element occurs more than n / 2 times,vwhich is more than all other elements combined, so it cannot be fully cancelled and is the candidate at the end.

Note:<br>
It relies on the assumption that the majority element always exists in the array, so no final verification pass is needed.<br>
if it were not guaranteed, a second pass counting the occurrences of final candidate would be required.

## Complexity

- **Time Complexity:** O(n), a single pass over the array, where n = nums.length.
- **Space Complexity:** O(1), only a fixed number of variables.

## Solution

```java
class Solution {
    public int majorityElement(int[] nums) {

        int candidate = 0;
        int votes = 0;

        for (int num : nums) {
            if (votes == 0) {
                candidate = num;
            }

            if (num == candidate) {
                votes++;
            } else {
                votes--;
            }
        }

        return candidate;
    }
}
```

[Raw .java file](./majority-element.java)
