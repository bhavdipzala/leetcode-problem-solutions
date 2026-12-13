# LeetCode Problem Solutions

<!-- AUTO-GENERATED:START:BADGES -->
![Language](https://img.shields.io/badge/Language-Java-orange) ![Solved](https://img.shields.io/badge/Solved-14-blue) ![License](https://img.shields.io/badge/License-MIT-green)
<!-- AUTO-GENERATED:END:BADGES -->

A running collection of my LeetCode problem solutions in Java, with short notes on my approach and time/space complexity for each.<br>
Solutions are organised by difficulty and synced automatically from my accepted LeetCode solutions using a small local automation tool built specifically for this repository as I work through more problems.<br>
Each entry reflects my current, most recently accepted solution for that problem, not a history of every attempt, and every solution here has been accepted and passed LeetCode's own test cases.

## Progress

<!-- AUTO-GENERATED:START:PROGRESS -->
_Problems solved so far, with a breakdown by difficulty._

| Difficulty | Solved | Share |
|------------|-------:|-------|
| Easy | 11 | ████████████████ |
| Medium | 3 | ████ |
| Hard | 0 |  |
| **Total** | **14** | |
<!-- AUTO-GENERATED:END:PROGRESS -->

## LeetCode Problems

<!-- AUTO-GENERATED:START:PROBLEMS -->
_Problems solved, ordered by date solved within each difficulty, most recent first._

### Easy

|   | Problem | Solution | Topics |
|--:|---------|----------|--------|
| 1 | [1. Two Sum](https://leetcode.com/problems/two-sum/) | [View](./solutions/easy/LC-0001-two-sum/) | Array, Hash Table |
| 2 | [169. Majority Element](https://leetcode.com/problems/majority-element/) | [View](./solutions/easy/LC-0169-majority-element/) | Array, Hash Table, Divide and Conquer, Sorting, Counting, Boyer–Moore Majority Vote Algorithm |
| 3 | [136. Single Number](https://leetcode.com/problems/single-number/) | [View](./solutions/easy/LC-0136-single-number/) | Array, Bit Manipulation |
| 4 | [485. Max Consecutive Ones](https://leetcode.com/problems/max-consecutive-ones/) | [View](./solutions/easy/LC-0485-max-consecutive-ones/) | Array |
| 5 | [268. Missing Number](https://leetcode.com/problems/missing-number/) | [View](./solutions/easy/LC-0268-missing-number/) | Array, Hash Table, Math, Binary Search, Bit Manipulation, Sorting |
| 6 | [283. Move Zeroes](https://leetcode.com/problems/move-zeroes/) | [View](./solutions/easy/LC-0283-move-zeroes/) | Array, Two Pointers |
| 7 | [26. Remove Duplicates from Sorted Array](https://leetcode.com/problems/remove-duplicates-from-sorted-array/) | [View](./solutions/easy/LC-0026-remove-duplicates-from-sorted-array/) | Array, Two Pointers |
| 8 | [412. Fizz Buzz](https://leetcode.com/problems/fizz-buzz/) | [View](./solutions/easy/LC-0412-fizz-buzz/) | Math, String, Simulation |
| 9 | [509. Fibonacci Number](https://leetcode.com/problems/fibonacci-number/) | [View](./solutions/easy/LC-0509-fibonacci-number/) | Math, Dynamic Programming, Recursion, Memoization |
| 10 | [507. Perfect Number](https://leetcode.com/problems/perfect-number/) | [View](./solutions/easy/LC-0507-perfect-number/) | Math |
| 11 | [9. Palindrome Number](https://leetcode.com/problems/palindrome-number/) | [View](./solutions/easy/LC-0009-palindrome-number/) | Math |

### Medium

|   | Problem | Solution | Topics |
|--:|---------|----------|--------|
| 1 | [2149. Rearrange Array Elements by Sign](https://leetcode.com/problems/rearrange-array-elements-by-sign/) | [View](./solutions/medium/LC-2149-rearrange-array-elements-by-sign/) | Array, Two Pointers, Simulation |
| 2 | [189. Rotate Array](https://leetcode.com/problems/rotate-array/) | [View](./solutions/medium/LC-0189-rotate-array/) | Array, Math, Two Pointers |
| 3 | [7. Reverse Integer](https://leetcode.com/problems/reverse-integer/) | [View](./solutions/medium/LC-0007-reverse-integer/) | Math |

### Hard

|   | Problem | Solution | Topics |
|--:|---------|----------|--------|
<!-- AUTO-GENERATED:END:PROBLEMS -->

## Topics Breakdown

<!-- AUTO-GENERATED:START:TOPICS -->
_Problems solved per topic. A problem can have multiple topics, so the counts overlap._

<table><tr><td valign="top">

| Topic | Problems |
|-------|--------:|
| Array | 9 |
| Math | 7 |
| Two Pointers | 4 |
| Hash Table | 3 |
| Bit Manipulation | 2 |
| Simulation | 2 |
| Sorting | 2 |
| Binary Search | 1 |

</td><td valign="top">

| Topic | Problems |
|-------|--------:|
| Boyer–Moore Majority Vote Algorithm | 1 |
| Counting | 1 |
| Divide and Conquer | 1 |
| Dynamic Programming | 1 |
| Memoization | 1 |
| Recursion | 1 |
| String | 1 |

</td></tr></table>
<!-- AUTO-GENERATED:END:TOPICS -->

## Repository Structure

```
leetcode-problem-solutions/
├── solutions/
│   ├── easy/
│   │   ├── LC-{problem-number}-{problem-title}/
│   │   │   ├── meta.json
│   │   │   ├── README.md
│   │   │   └── {problem-title}.java
│   │   └── ...
│   ├── medium/
│   │   └── ...
│   └── hard/
│       └── ...
│
├── scripts/
│   ├── generate-readme.js   (rebuilds this file's generated sections)
│   ├── regenerate-all.js    (retroactively applies a template/naming change)
│   └── lib/                 (README/naming/commit-message design)
├── README.md
├── LICENSE
└── .github/
    └── workflows/
        ├── update-readme.yml      (reconciles this file on every push)
        └── consistency-audit.yml  (scheduled integrity check, read-only)
```

Directories are grouped by difficulty first, then named `LC-{4-digit problem number}-{slug}`, for example `solutions/medium/LC-0012-integer-to-roman/`.

Each problem directory contains:
- `meta.json`: the canonical data for this solve (title, difficulty, topics, timestamps...); `README.md` is generated from it
- `README.md`: problem metadata, approach, complexity, and the full solution source
- `{problem-title}.java`: the submitted Java solution on its own

## Repository Maintenance

Solutions are synced from LeetCode using a small local automation tool built specifically for this repository. No third-party LeetCode-to-GitHub service is used.

The repository is maintained through a custom local automation workflow which detects accepted LeetCode solutions, collects the title, metadata, and submitted code, and commits and pushes solution files to the repository. A separate scheduled check runs independently to confirm the repository stays internally consistent over time.
