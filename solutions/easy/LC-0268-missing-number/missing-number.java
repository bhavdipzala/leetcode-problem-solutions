/**
Approach:
- find the expected sum of numbers 0 to n using the formula n * (n + 1) / 2, where n = nums.length.
- find the actual sum of all elements in the array.
- the difference (expected - actual) is the missing number.

Overflow handling:
under the given constraint n <= 10^4, both n * (n + 1) fit in int.

Time: O(n), a single pass to sum the array.
Space: O(1), only a fixed number of variables.
*/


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
