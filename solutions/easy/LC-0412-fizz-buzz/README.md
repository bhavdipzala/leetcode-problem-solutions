# LeetCode 412. Fizz Buzz

- **LeetCode:** https://leetcode.com/problems/fizz-buzz/
- **Difficulty:** ![Easy](https://img.shields.io/badge/-Easy-brightgreen)
- **Topics:** Math, String, Simulation

## Approach

- iterate from 1 up to n.
- for each number:
  - if divisible by both 3 and 5, add "FizzBuzz".
  - if divisible by 3, add "Fizz".
  - if divisible by 5, add "Buzz".
  - else, convert the number to a string and add it to the list.
- return the resulting list.

## Complexity

- **Time Complexity:** O(n), iterate from 1 up to n with constant-time operations per iteration.
- **Space Complexity:** O(n), the result list stores n strings.

## Solution

```java
class Solution {
    public List<String> fizzBuzz(int n) {

        List<String> list = new ArrayList<>();

        for (int i = 1; i <= n; i++){

            if (i % 3 == 0 && i % 5 == 0){
                list.add("FizzBuzz");
            } else if (i % 3 == 0){
                list.add("Fizz");
            } else if (i % 5 == 0){
                list.add("Buzz");
            } else list.add(String.valueOf(i));

        }

        return list;
        
    }
}
```

[Raw .java file](./fizz-buzz.java)
