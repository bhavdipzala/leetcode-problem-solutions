/**
Approach:
- if n <= 1, return n (F(0) = 0, F(1) = 1).
- initialise prev1 = 1 and prev2 = 0, the two previous fib numbers.
- iterate i from 2 up to n:
  - calculate the current fib: curr = prev1 + prev2.
  - shift forward for the next iteration: prev2 = prev1, prev1 = curr.
- return prev1, which holds the curr fib (F(n)) after the loop.

Time: O(n), iterate from 2 up to n; loop runs n - 1 times.
Space: O(1), only a fixed number of variables.
*/


class Solution {
    public int fib(int n) {

        if (n <= 1) return n;

        int prev1 = 1;
        int prev2 = 0;

        for (int i = 2; i <= n; i++) {
            int curr = prev1 + prev2;

            prev2 = prev1;
            prev1 = curr;
        }

        return prev1;
        
    }
}
