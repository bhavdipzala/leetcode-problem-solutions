/**
Approach:
- XOR all the elements of the array:
  - x ^ x = 0, so equal elements cancel out.
  - x ^ 0 = x, so XOR with 0 leaves a number unchanged.
- since every element appears twice except one, all pairs cancel and the single number remains.

Note:
XOR is commutative and associative, so the order of the elements doesn't matter and the pairs cancel even when they are not adjacent or sorted.

Time: O(n), a single pass over the array, where n = nums.length.
Space: O(1), only a fixed number of variables.
*/


class Solution {
    public int singleNumber(int[] nums) {

        int result = 0;

        for (int num : nums) {
            result ^= num;
        }

        return result;
        
    }
}
