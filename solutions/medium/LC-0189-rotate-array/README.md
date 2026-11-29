# LeetCode 189. Rotate Array

- **LeetCode:** https://leetcode.com/problems/rotate-array/
- **Difficulty:** ![Medium](https://img.shields.io/badge/-Medium-yellow)
- **Topics:** Array, Math, Two Pointers

## Approach

- let n = nums.length. Rotating by n is the identity, so normalise k = k % n to handle rotations greater than the array length.
- use three reversals to rotate the array to the right by k:
  - reverse the first n - k elements (indices 0 to n-k-1).
  - reverse the last k elements (indices n - k to n - 1).
  - reverse the entire array (indices 0 to n - 1).
- why it works: reversing each block and then the whole array swaps the two blocks and restores the original order within each block.

(Left rotation: For a left rotation by k, split at k instead: reverse the first k elements, then the last n - k, then the entire array.)

Note: Relies on the constraints n >= 1 and k >= 0, which keep k % n valid.<br>
If empty arrays were allowed (n >= 0), an early return for n == 0 would be needed.

## Complexity

- **Time Complexity:** O(n), each element is swapped at most twice, requiring about n swaps in total.
- **Space Complexity:** O(1), the array is rotated in place with a fixed number of variables.

## Solution

```java
class Solution {
    public void rotate(int[] nums, int k) {

        int n = nums.length;
        k = k % n;

        reverse(nums, 0, n-k-1);
        reverse(nums, n-k, n-1);
        reverse(nums, 0, n-1);
    }

    void reverse(int[] arr, int low, int high) {
        while (low < high) {
            int temp = arr[low];
            arr[low] = arr[high];
            arr[high] = temp;

            low++;
            high--;
        }
    }
}
```

[Raw .java file](./rotate-array.java)
