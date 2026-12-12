<div align="center">

# LeetCode Solutions

**35 problems solved · clean Java · time and space stated for every one**

![Solved](https://img.shields.io/badge/Solved-35-2ea44f?style=flat-square)
![Easy](https://img.shields.io/badge/Easy-10-00B8A3?style=flat-square)
![Medium](https://img.shields.io/badge/Medium-18-FFB800?style=flat-square)
![Hard](https://img.shields.io/badge/Hard-7-EF4743?style=flat-square)
![Java](https://img.shields.io/badge/Language-Java-ED8B00?style=flat-square&logo=openjdk&logoColor=white)

[Problem Index](#problem-index) · [Patterns](#patterns) · [Highlights](#highlights) · [Run Locally](#run-locally) · [Connect](#connect)

</div>

---

## About

My Java solutions to LeetCode problems. I solve them to understand *why* an approach works, not just to get an Accepted verdict. Every problem has its own folder with the solution and the original problem statement.

Each solution follows four habits:

- **Right tool first.** The data structure fits the access pattern: hash map, stack, heap, `TreeMap`, union-find.
- **Complexity stated.** Time and space are listed for every problem below.
- **Edge cases handled.** Large results use `long` and modular arithmetic where overflow is possible (1201, 1524, 3505, 3789, 3934, 3947), and `BigInteger` where products grow without bound (3411).
- **Readable code.** Clear names, small helpers, no tricks for their own sake.

Most recent problems come from LeetCode's Daily Challenge. The rest come from study lists.

---

## Problem Index

Sorted by LeetCode number. Click the problem name for the LeetCode page and **Code** for my solution.

| # | Problem | Level | Technique | Time | Space | |
|---:|---|:---:|---|:---:|:---:|:---:|
| 1 | [Two Sum](https://leetcode.com/problems/two-sum/) | 🟢 Easy | HashMap, one pass | O(n) | O(n) | [Code](./0001-two-sum/) |
| 53 | [Maximum Subarray](https://leetcode.com/problems/maximum-subarray/) | 🟡 Medium | Kadane's algorithm, DP | O(n) | O(1) | [Code](./0053-maximum-subarray/) |
| 150 | [Evaluate Reverse Polish Notation](https://leetcode.com/problems/evaluate-reverse-polish-notation/) | 🟡 Medium | Stack | O(n) | O(n) | [Code](./0002-evaluate-reverse-polish-notation/)¹ |
| 169 | [Majority Element](https://leetcode.com/problems/majority-element/) | 🟢 Easy | Boyer–Moore voting | O(n) | O(1) | [Code](./0169-majority-element/) |
| 283 | [Move Zeroes](https://leetcode.com/problems/move-zeroes/) | 🟢 Easy | Two pointers, in-place | O(n) | O(1) | [Code](./0283-move-zeroes/) |
| 453 | [Minimum Moves to Equal Array Elements](https://leetcode.com/problems/minimum-moves-to-equal-array-elements/) | 🟡 Medium | Math, arrays | O(n) | O(1) | [Code](./0453-minimum-moves-to-equal-array-elements/) |
| 462 | [Minimum Moves to Equal Array Elements II](https://leetcode.com/problems/minimum-moves-to-equal-array-elements-ii/) | 🟡 Medium | Sorting, median | O(n log n) | O(log n)² | [Code](./0462-minimum-moves-to-equal-array-elements-ii/) |
| 1201 | [Ugly Number III](https://leetcode.com/problems/ugly-number-iii/) | 🟡 Medium | Binary search on the answer, inclusion–exclusion | O(log M)⁴ | O(1) | [Code](./1201-ugly-number-iii/) |
| 1202 | [Smallest String With Swaps](https://leetcode.com/problems/smallest-string-with-swaps/) | 🟡 Medium | Connected components (DFS), sort per component | O(n log n + p)⁴ | O(n + p) | [Code](./1202-smallest-string-with-swaps/) |
| 1203 | [Sort Items by Groups Respecting Dependencies](https://leetcode.com/problems/sort-items-by-groups-respecting-dependencies/) | 🔴 Hard | Two-level topological sort | O(n + m + e)⁴ | O(n + m + e) | [Code](./1203-sort-items-by-groups-respecting-dependencies/) |
| 1352 | [Product of the Last K Numbers](https://leetcode.com/problems/product-of-the-last-k-numbers/) | 🟡 Medium | Prefix products, reset on zero | O(1) per call | O(n) | [Code](./1352-product-of-the-last-k-numbers/) |
| 1357 | [Apply Discount Every n Orders](https://leetcode.com/problems/apply-discount-every-n-orders/) | 🟡 Medium | Class design, HashMap price lookup | O(items) per bill | O(products) | [Code](./1357-apply-discount-every-n-orders/) |
| 1524 | [Number of Sub-arrays With Odd Sum](https://leetcode.com/problems/number-of-sub-arrays-with-odd-sum/) | 🟡 Medium | Prefix sums, parity counting | O(n) | O(1) | [Code](./1524-number-of-sub-arrays-with-odd-sum/) |
| 1882 | [Process Tasks Using Servers](https://leetcode.com/problems/process-tasks-using-servers/) | 🟡 Medium | Two heaps (free and busy servers) | O((n + m) log n)⁴ | O(n) | [Code](./1882-process-tasks-using-servers/) |
| 2076 | [Process Restricted Friend Requests](https://leetcode.com/problems/process-restricted-friend-requests/) | 🔴 Hard | Union-Find | O(q · r)⁴ | O(n) | [Code](./2076-process-restricted-friend-requests/) |
| 2097 | [Valid Arrangement of Pairs](https://leetcode.com/problems/valid-arrangement-of-pairs/) | 🔴 Hard | Eulerian path (Hierholzer's algorithm) | O(p)⁴ | O(p) | [Code](./2097-valid-arrangement-of-pairs/) |
| 2124 | [Check if All A's Appears Before All B's](https://leetcode.com/problems/check-if-all-as-appears-before-all-bs/) | 🟢 Easy | Single pass, flag | O(n) | O(1) | [Code](./2124-check-if-all-as-appears-before-all-bs/) |
| 2243 | [Calculate Digit Sum of a String](https://leetcode.com/problems/calculate-digit-sum-of-a-string/) | 🟢 Easy | String simulation | O(n) per round | O(n) | [Code](./2243-calculate-digit-sum-of-a-string/) |
| 2567 | [Minimum Score by Changing Two Elements](https://leetcode.com/problems/minimum-score-by-changing-two-elements/) | 🟡 Medium | Sorting, best of three cases | O(n log n) | O(log n)² | [Code](./2567-minimum-score-by-changing-two-elements/) |
| 2911 | [Minimum Changes to Make K Semi-palindromes](https://leetcode.com/problems/minimum-changes-to-make-k-semi-palindromes/) | 🔴 Hard | Precomputation, partition DP | ≈ O(n³ log n + n²k) | O(n²) | [Code](./2911-minimum-changes-to-make-k-semi-palindromes/) |
| 3041 | [Maximize Consecutive Elements in an Array After Modification](https://leetcode.com/problems/maximize-consecutive-elements-in-an-array-after-modification/) | 🔴 Hard | Sorting, DP keyed by value | O(n log n) | O(n) | [Code](./3041-maximize-consecutive-elements-in-an-array-after-modification/) |
| 3331 | [Find Subtree Sizes After Changes](https://leetcode.com/problems/find-subtree-sizes-after-changes/) | 🟡 Medium | Tree DFS, nearest same-letter ancestor | O(n) | O(n) | [Code](./3331-find-subtree-sizes-after-changes/) |
| 3360 | [Stone Removal Game](https://leetcode.com/problems/stone-removal-game/) | 🟢 Easy | Simulation | O(1) | O(1) | [Code](./3360-stone-removal-game/) |
| 3364 | [Minimum Positive Sum Subarray](https://leetcode.com/problems/minimum-positive-sum-subarray/) | 🟢 Easy | Subarray enumeration | O(n²) | O(1) | [Code](./3364-minimum-positive-sum-subarray/) |
| 3411 | [Maximum Subarray With Equal Products](https://leetcode.com/problems/maximum-subarray-with-equal-products/) | 🟢 Easy | Subarray enumeration, `BigInteger` gcd and lcm | O(n²)⁵ | O(1) | [Code](./3411-maximum-subarray-with-equal-products/) |
| 3505 | [Minimum Operations to Make Elements Within K Subarrays Equal](https://leetcode.com/problems/minimum-operations-to-make-elements-within-k-subarrays-equal/) | 🔴 Hard | Sliding-window median (TreeMaps), DP | O(n log x + nk)³ | O(nk) | [Code](./3505-minimum-operations-to-make-elements-within-k-subarrays-equal/) |
| 3561 | [Resulting String After Adjacent Removals](https://leetcode.com/problems/resulting-string-after-adjacent-removals/) | 🟡 Medium | Stack (`StringBuilder`) | O(n) | O(n) | [Code](./3561-resulting-string-after-adjacent-removals/) |
| 3693 | [Climbing Stairs II](https://leetcode.com/problems/climbing-stairs-ii/) | 🟡 Medium | Dynamic programming | O(n) | O(n) | [Code](./3693-climbing-stairs-ii/) |
| 3736 | [Minimum Moves to Equal Array Elements III](https://leetcode.com/problems/minimum-moves-to-equal-array-elements-iii/) | 🟢 Easy | Greedy, math | O(n) | O(1) | [Code](./3736-minimum-moves-to-equal-array-elements-iii/) |
| 3789 | [Minimum Cost to Acquire Required Items](https://leetcode.com/problems/minimum-cost-to-acquire-required-items/) | 🟡 Medium | Greedy, math | O(1) | O(1) | [Code](./3789-minimum-cost-to-acquire-required-items/) |
| 3884 | [First Matching Character From Both Ends](https://leetcode.com/problems/first-matching-character-from-both-ends/) | 🟢 Easy | Two pointers from both ends | O(n) | O(1) | [Code](./3884-first-matching-character-from-both-ends/) |
| 3922 | [Minimum Flips to Make Binary String Coherent](https://leetcode.com/problems/minimum-flips-to-make-binary-string-coherent/) | 🟡 Medium | Counting, case analysis | O(n) | O(1) | [Code](./3922-minimum-flips-to-make-binary-string-coherent/) |
| 3934 | [Smallest Unique Subarray](https://leetcode.com/problems/smallest-unique-subarray/) | 🔴 Hard | Binary search on length, rolling hash | O(n log n) | O(n) | [Code](./3934-smallest-unique-subarray/) |
| 3946 | [Maximum Number of Items From Sale I](https://leetcode.com/problems/maximum-number-of-items-from-sale-i/) | 🟡 Medium | 0/1 knapsack DP | O(n² + n·b)⁴ | O(b) | [Code](./3946-maximum-number-of-items-from-sale-i/) |
| 3947 | [Maximum Number of Items From Sale II](https://leetcode.com/problems/maximum-number-of-items-from-sale-ii/) | 🟡 Medium | Divisor-count sieve, sorting, greedy | O(n log n) | O(n) | [Code](./3947-maximum-number-of-items-from-sale-ii/) |

<sub>¹ The folder is named `0002-…` after its position in a LeetCode study list. The official problem number is 150.<br>
² Space comes from the sort's recursion stack. No extra array is allocated.<br>
³ `n` is the array length, `x` the subarray length and `k` the number of subarrays.<br>
⁴ `n` is the input size. `p` is the number of pairs or edges, `m` the number of groups (1203) or tasks (1882), `e` the number of dependencies, `M` the binary-search range (2·10⁹), `q` the number of requests, `r` the number of restrictions and `b` the budget. Union-Find uses path compression, so each `find` is close to constant time.<br>
⁵ Counts `BigInteger` operations. Each one costs more than a constant-time `int` operation.</sub>

---

## Patterns

The same ideas keep coming back. This table maps each pattern to the signal that points to it and to the problems here that use it.

| Pattern | Spot it when… | Problems |
|---|---|---|
| **Hash map lookup** | You need a complement, a price or a frequency in O(1). | 1, 1357, 3934 |
| **Two pointers, in-place** | An array must be rearranged without extra memory, or you compare from both ends. | 283, 3884 |
| **Stack** | The most recent unresolved item matters, as in postfix expressions, nesting or adjacent removals. | 150, 3561 |
| **Voting / counting** | One value is guaranteed to fill more than half the array. | 169 |
| **Kadane / running DP** | You want the best contiguous run ending at each index. | 53 |
| **Prefix sums, products and parity** | Range queries or subarray counts depend on a running total. | 1352, 1524 |
| **Binary search on the answer** | You can test whether a value works, and a larger value never breaks it. | 1201, 3934 |
| **Median** | You minimize total absolute distance to one target value. | 462, 3505 |
| **Math reformulation** | An operation can be rewritten as a simpler equivalent. Incrementing *n − 1* elements is the same as decrementing one. | 453, 3736 |
| **Inclusion–exclusion** | You count items divisible by any of several numbers without double counting. | 1201 |
| **Greedy** | Each choice has an obvious cheapest option, such as a bundle versus buying separately. | 3736, 3789, 3947 |
| **Counting and case analysis** | A handful of cases cover every optimal choice, so compute each and keep the best. | 2567, 3922 |
| **Partition DP** | You split a sequence into *k* segments at minimum total cost. | 2911, 3505 |
| **Step DP** | Each state depends on a few earlier states plus a transition cost. | 3693, 3041 |
| **0/1 knapsack** | Each item is taken at most once under a budget. | 3946 |
| **Graph components** | Allowed swaps or links make groups that can be handled independently. | 1202, 2076 |
| **Topological sort** | Items must come after the things they depend on. | 1203 |
| **Eulerian path** | You must use every edge exactly once, as when chaining pairs end to start. | 2097 |
| **Heap / priority queue** | You repeatedly need the best available item as the state changes over time. | 1882 |
| **Tree DFS with ancestor state** | A node's answer depends on its ancestors or its subtree. | 3331 |
| **Rolling hash** | You compare many equal-length windows for equality. | 3934 |
| **Ordered multiset** | You need order statistics while a window slides. | 3505 |
| **Class design** | The problem asks for an object whose methods are called many times, so state is kept between calls. | 1352, 1357 |
| **Simulation / enumeration** | The process is spelled out, or brute force is clear and fast enough. | 2124, 2243, 3360, 3364, 3411 |

---

## Highlights

**1524 · Number of Sub-arrays With Odd Sum** 🟡
A subarray sum is odd exactly when its two bounding prefix sums differ in parity. Keep a count of even and odd prefixes seen so far, and each new prefix adds that many subarrays. One pass, O(1) space. [Code →](./1524-number-of-sub-arrays-with-odd-sum/)

**3789 · Minimum Cost to Acquire Required Items** 🟡
Buy matching pairs at the cheaper of "one combined item" or "one of each". Then cover the leftover of the larger need with the cheaper of the single item or the combined item. Math only, O(1). [Code →](./3789-minimum-cost-to-acquire-required-items/)

**3505 · Minimum Operations to Make Elements Within K Subarrays Equal** 🔴
1. Making a window's elements equal costs least at the window's **median**.
2. Two `TreeMap` multisets split the sliding window into a lower and an upper half, each with a running sum. This gives every window's cost in O(log x) per slide.
3. A DP over positions then picks `k` **non-overlapping** windows with the lowest total cost.

[Code →](./3505-minimum-operations-to-make-elements-within-k-subarrays-equal/)

**2911 · Minimum Changes to Make K Semi-palindromes** 🔴
1. **Precompute** `cost[i][j]`, the fewest letter changes that turn `s[i..j]` into a semi-palindrome. Try every proper divisor `d` of the length and compare characters inside each stride-`d` group.
2. **Partition DP** `dp[i][parts]` splits the string into exactly `k` pieces at minimum total cost.

[Code →](./2911-minimum-changes-to-make-k-semi-palindromes/)

**1203 · Sort Items by Groups Respecting Dependencies** 🔴
1. Give every ungrouped item a group of its own, so each item belongs to exactly one group.
2. Build two dependency graphs, one between items and one between groups, and run a **topological sort** (Kahn's algorithm) on each. If either sort cannot place every node, there is a cycle and the answer is empty.
3. Write out the groups in their sorted order, and inside each group write its items in their sorted order.

[Code →](./1203-sort-items-by-groups-respecting-dependencies/)

**2097 · Valid Arrangement of Pairs** 🔴
Treat each pair as a directed edge. A valid arrangement uses every edge once, which is an **Eulerian path**. Start at the node whose out-degree exceeds its in-degree by one (any node if there is none). Hierholzer's algorithm walks edges with a stack and records nodes as they get stuck. Reversing that record gives the path. [Code →](./2097-valid-arrangement-of-pairs/)

---

## Run Locally

Solutions use LeetCode's `Solution` class format. LeetCode supplies the imports and the test harness, so running one locally takes three steps:

1. Copy the solution into a file named `Solution.java`.
2. Add `import java.util.*;` at the top.
3. Add a driver class next to it. For example, for Two Sum:

```java
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Solution s = new Solution();
        int[] result = s.twoSum(new int[]{2, 7, 11, 15}, 9);
        System.out.println(Arrays.toString(result)); // [0, 1]
    }
}
```

```bash
javac Solution.java Main.java
java Main
```

## Repository Layout

```text
Leetcode/
├── README.md
├── 0001-two-sum/
│   ├── 0001-two-sum.java        # solution in LeetCode's Solution class format
│   └── README.md                # problem statement
├── 0053-maximum-subarray/
│   ├── 0053-maximum-subarray.java
│   └── README.md
└── …                            # one folder per problem
```

## Up Next

**Linked Lists · Backtracking · Tries · Monotonic Stack · Bit Manipulation · more Dynamic Programming and Graphs**

---

## Connect

I am building a strong foundation in Java, data structures and algorithms on the way to full-stack software engineering.

[![GitHub](https://img.shields.io/badge/GitHub-Sneha--2156-181717?style=for-the-badge&logo=github&logoColor=white)](https://github.com/Sneha-2156)
[![LinkedIn](https://img.shields.io/badge/LinkedIn-Sneha%20M%20B-0A66C2?style=for-the-badge&logo=linkedin&logoColor=white)](https://www.linkedin.com/in/sneha-m-b-09a70038a)

<div align="center">

<sub>If this repository helped you, consider giving it a ⭐</sub>

</div>
