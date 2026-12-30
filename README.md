<div align="center">
 
# LeetCode Solutions
 
**59 problems solved · clean Java · time and space stated for every one**
 
![Solved](https://img.shields.io/badge/Solved-59-2ea44f?style=flat-square)
![Easy](https://img.shields.io/badge/Easy-16-00B8A3?style=flat-square)
![Medium](https://img.shields.io/badge/Medium-30-FFB800?style=flat-square)
![Hard](https://img.shields.io/badge/Hard-13-EF4743?style=flat-square)
![Java](https://img.shields.io/badge/Language-Java-ED8B00?style=flat-square&logo=openjdk&logoColor=white)
 
[Problem Index](#problem-index) · [Patterns](#patterns) · [Highlights](#highlights) · [Run Locally](#run-locally) · [Connect](#connect)
 
</div>
 
---
 
## About
 
My Java solutions to LeetCode problems. I solve them to understand *why* an approach works, not just to get an Accepted verdict. Every problem has its own folder with the solution and the original problem statement.
 
Each solution follows four habits:
 
- **Right tool first.** The data structure fits the access pattern: hash map, stack, heap, `TreeMap`, union-find.
- **Complexity stated.** Time and space are listed for every problem below.
- **Edge cases handled.** Large results use `long` and modular arithmetic where overflow is possible (1201, 1524, 3505, 2104, 2256, 2262, 3500, 3732, 3789, 3934, 3947), and `BigInteger` where products grow without bound (3411).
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
| 319 | [Bulb Switcher](https://leetcode.com/problems/bulb-switcher/) | 🟡 Medium | Math: only perfect squares stay on | O(1) | O(1) | [Code](./0319-bulb-switcher/) |
| 453 | [Minimum Moves to Equal Array Elements](https://leetcode.com/problems/minimum-moves-to-equal-array-elements/) | 🟡 Medium | Math, arrays | O(n) | O(1) | [Code](./0453-minimum-moves-to-equal-array-elements/) |
| 462 | [Minimum Moves to Equal Array Elements II](https://leetcode.com/problems/minimum-moves-to-equal-array-elements-ii/) | 🟡 Medium | Sorting, median | O(n log n) | O(log n)² | [Code](./0462-minimum-moves-to-equal-array-elements-ii/) |
| 672 | [Bulb Switcher II](https://leetcode.com/problems/bulb-switcher-ii/) | 🟡 Medium | Case analysis on small n and presses | O(1) | O(1) | [Code](./0672-bulb-switcher-ii/) |
| 1201 | [Ugly Number III](https://leetcode.com/problems/ugly-number-iii/) | 🟡 Medium | Binary search on the answer, inclusion–exclusion | O(log M)⁴ | O(1) | [Code](./1201-ugly-number-iii/) |
| 1202 | [Smallest String With Swaps](https://leetcode.com/problems/smallest-string-with-swaps/) | 🟡 Medium | Connected components (DFS), sort per component | O(n log n + p)⁴ | O(n + p) | [Code](./1202-smallest-string-with-swaps/) |
| 1203 | [Sort Items by Groups Respecting Dependencies](https://leetcode.com/problems/sort-items-by-groups-respecting-dependencies/) | 🔴 Hard | Two-level topological sort | O(n + m + e)⁴ | O(n + m + e) | [Code](./1203-sort-items-by-groups-respecting-dependencies/) |
| 1352 | [Product of the Last K Numbers](https://leetcode.com/problems/product-of-the-last-k-numbers/) | 🟡 Medium | Prefix products, reset on zero | O(1) per call | O(n) | [Code](./1352-product-of-the-last-k-numbers/) |
| 1357 | [Apply Discount Every n Orders](https://leetcode.com/problems/apply-discount-every-n-orders/) | 🟡 Medium | Class design, HashMap price lookup | O(items) per bill | O(products) | [Code](./1357-apply-discount-every-n-orders/) |
| 1524 | [Number of Sub-arrays With Odd Sum](https://leetcode.com/problems/number-of-sub-arrays-with-odd-sum/) | 🟡 Medium | Prefix sums, parity counting | O(n) | O(1) | [Code](./1524-number-of-sub-arrays-with-odd-sum/) |
| 1844 | [Replace All Digits with Characters](https://leetcode.com/problems/replace-all-digits-with-characters/) | 🟢 Easy | String simulation | O(n) | O(n) | [Code](./1844-replace-all-digits-with-characters/) |
| 1882 | [Process Tasks Using Servers](https://leetcode.com/problems/process-tasks-using-servers/) | 🟡 Medium | Two heaps (free and busy servers) | O((n + m) log n)⁴ | O(n) | [Code](./1882-process-tasks-using-servers/) |
| 1961 | [Check If String Is a Prefix of Array](https://leetcode.com/problems/check-if-string-is-a-prefix-of-array/) | 🟢 Easy | Incremental string building | O(w · n)⁶ | O(n) | [Code](./1961-check-if-string-is-a-prefix-of-array/) |
| 1992 | [Find All Groups of Farmland](https://leetcode.com/problems/find-all-groups-of-farmland/) | 🟡 Medium | Grid DFS, bounding box per region | O(m · n) | O(m · n) | [Code](./1992-find-all-groups-of-farmland/) |
| 2053 | [Kth Distinct String in an Array](https://leetcode.com/problems/kth-distinct-string-in-an-array/) | 🟢 Easy | HashMap frequency count | O(n) | O(n) | [Code](./2053-kth-distinct-string-in-an-array/) |
| 2060 | [Check if an Original String Exists Given Two Encoded Strings](https://leetcode.com/problems/check-if-an-original-string-exists-given-two-encoded-strings/) | 🔴 Hard | DFS with memo on (i, j, length difference) | O(n · m · D)⁶ | O(n · m · D) | [Code](./2060-check-if-an-original-string-exists-given-two-encoded-strings/) |
| 2076 | [Process Restricted Friend Requests](https://leetcode.com/problems/process-restricted-friend-requests/) | 🔴 Hard | Union-Find | O(q · r)⁴ | O(n) | [Code](./2076-process-restricted-friend-requests/) |
| 2086 | [Minimum Number of Food Buckets to Feed the Hamsters](https://leetcode.com/problems/minimum-number-of-food-buckets-to-feed-the-hamsters/) | 🟡 Medium | Greedy, place to the right first | O(n) | O(n) | [Code](./2086-minimum-number-of-food-buckets-to-feed-the-hamsters/) |
| 2088 | [Count Fertile Pyramids in a Land](https://leetcode.com/problems/count-fertile-pyramids-in-a-land/) | 🔴 Hard | Grid DP, one pass per direction | O(m · n) | O(m · n) | [Code](./2088-count-fertile-pyramids-in-a-land/) |
| 2097 | [Valid Arrangement of Pairs](https://leetcode.com/problems/valid-arrangement-of-pairs/) | 🔴 Hard | Eulerian path (Hierholzer's algorithm) | O(p)⁴ | O(p) | [Code](./2097-valid-arrangement-of-pairs/) |
| 2104 | [Sum of Subarray Ranges](https://leetcode.com/problems/sum-of-subarray-ranges/) | 🟡 Medium | Subarray enumeration, running min and max | O(n²) | O(1) | [Code](./2104-sum-of-subarray-ranges/) |
| 2124 | [Check if All A's Appears Before All B's](https://leetcode.com/problems/check-if-all-as-appears-before-all-bs/) | 🟢 Easy | Single pass, flag | O(n) | O(1) | [Code](./2124-check-if-all-as-appears-before-all-bs/) |
| 2243 | [Calculate Digit Sum of a String](https://leetcode.com/problems/calculate-digit-sum-of-a-string/) | 🟢 Easy | String simulation | O(n) per round | O(n) | [Code](./2243-calculate-digit-sum-of-a-string/) |
| 2256 | [Minimum Average Difference](https://leetcode.com/problems/minimum-average-difference/) | 🟡 Medium | Prefix sum | O(n) | O(1) | [Code](./2256-minimum-average-difference/) |
| 2262 | [Total Appeal of A String](https://leetcode.com/problems/total-appeal-of-a-string/) | 🔴 Hard | Contribution counting, last seen index | O(n) | O(1) | [Code](./2262-total-appeal-of-a-string/) |
| 2295 | [Replace Elements in an Array](https://leetcode.com/problems/replace-elements-in-an-array/) | 🟡 Medium | HashMap from value to index | O(n + q)⁶ | O(n) | [Code](./2295-replace-elements-in-an-array/) |
| 2301 | [Match Substring After Replacement](https://leetcode.com/problems/match-substring-after-replacement/) | 🔴 Hard | Window matching, lookup table | O(n · m + k)⁶ | O(1) | [Code](./2301-match-substring-after-replacement/) |
| 2567 | [Minimum Score by Changing Two Elements](https://leetcode.com/problems/minimum-score-by-changing-two-elements/) | 🟡 Medium | Sorting, best of three cases | O(n log n) | O(log n)² | [Code](./2567-minimum-score-by-changing-two-elements/) |
| 2911 | [Minimum Changes to Make K Semi-palindromes](https://leetcode.com/problems/minimum-changes-to-make-k-semi-palindromes/) | 🔴 Hard | Precomputation, partition DP | ≈ O(n³ log n + n²k) | O(n²) | [Code](./2911-minimum-changes-to-make-k-semi-palindromes/) |
| 3041 | [Maximize Consecutive Elements in an Array After Modification](https://leetcode.com/problems/maximize-consecutive-elements-in-an-array-after-modification/) | 🔴 Hard | Sorting, DP keyed by value | O(n log n) | O(n) | [Code](./3041-maximize-consecutive-elements-in-an-array-after-modification/) |
| 3331 | [Find Subtree Sizes After Changes](https://leetcode.com/problems/find-subtree-sizes-after-changes/) | 🟡 Medium | Tree DFS, nearest same-letter ancestor | O(n) | O(n) | [Code](./3331-find-subtree-sizes-after-changes/) |
| 3360 | [Stone Removal Game](https://leetcode.com/problems/stone-removal-game/) | 🟢 Easy | Simulation | O(1) | O(1) | [Code](./3360-stone-removal-game/) |
| 3364 | [Minimum Positive Sum Subarray](https://leetcode.com/problems/minimum-positive-sum-subarray/) | 🟢 Easy | Subarray enumeration | O(n²) | O(1) | [Code](./3364-minimum-positive-sum-subarray/) |
| 3411 | [Maximum Subarray With Equal Products](https://leetcode.com/problems/maximum-subarray-with-equal-products/) | 🟢 Easy | Subarray enumeration, `BigInteger` gcd and lcm | O(n²)⁵ | O(1) | [Code](./3411-maximum-subarray-with-equal-products/) |
| 3500 | [Minimum Cost to Divide Array Into Subarrays](https://leetcode.com/problems/minimum-cost-to-divide-array-into-subarrays/) | 🔴 Hard | Prefix sums, partition DP | O(n²) | O(n) | [Code](./3500-minimum-cost-to-divide-array-into-subarrays/) |
| 3505 | [Minimum Operations to Make Elements Within K Subarrays Equal](https://leetcode.com/problems/minimum-operations-to-make-elements-within-k-subarrays-equal/) | 🔴 Hard | Sliding-window median (TreeMaps), DP | O(n log x + nk)³ | O(nk) | [Code](./3505-minimum-operations-to-make-elements-within-k-subarrays-equal/) |
| 3530 | [Maximum Profit from Valid Topological Order in DAG](https://leetcode.com/problems/maximum-profit-from-valid-topological-order-in-dag/) | 🔴 Hard | Bitmask DP over valid orders | O(n · 2ⁿ) | O(2ⁿ) | [Code](./3530-maximum-profit-from-valid-topological-order-in-dag/) |
| 3545 | [Minimum Deletions for At Most K Distinct Characters](https://leetcode.com/problems/minimum-deletions-for-at-most-k-distinct-characters/) | 🟢 Easy | Frequency count, remove the rarest | O(n) | O(n) | [Code](./3545-minimum-deletions-for-at-most-k-distinct-characters/) |
| 3561 | [Resulting String After Adjacent Removals](https://leetcode.com/problems/resulting-string-after-adjacent-removals/) | 🟡 Medium | Stack (`StringBuilder`) | O(n) | O(n) | [Code](./3561-resulting-string-after-adjacent-removals/) |
| 3693 | [Climbing Stairs II](https://leetcode.com/problems/climbing-stairs-ii/) | 🟡 Medium | Dynamic programming | O(n) | O(n) | [Code](./3693-climbing-stairs-ii/) |
| 3732 | [Maximum Product of Three Elements After One Replacement](https://leetcode.com/problems/maximum-product-of-three-elements-after-one-replacement/) | 🟡 Medium | Track extremes, compare cases | O(n) | O(1) | [Code](./3732-maximum-product-of-three-elements-after-one-replacement/) |
| 3736 | [Minimum Moves to Equal Array Elements III](https://leetcode.com/problems/minimum-moves-to-equal-array-elements-iii/) | 🟢 Easy | Greedy, math | O(n) | O(1) | [Code](./3736-minimum-moves-to-equal-array-elements-iii/) |
| 3738 | [Longest Non-Decreasing Subarray After Replacing at Most One Element](https://leetcode.com/problems/longest-non-decreasing-subarray-after-replacing-at-most-one-element/) | 🟡 Medium | Prefix and suffix run lengths | O(n) | O(n) | [Code](./3738-longest-non-decreasing-subarray-after-replacing-at-most-one-element/) |
| 3789 | [Minimum Cost to Acquire Required Items](https://leetcode.com/problems/minimum-cost-to-acquire-required-items/) | 🟡 Medium | Greedy, math | O(1) | O(1) | [Code](./3789-minimum-cost-to-acquire-required-items/) |
| 3842 | [Toggle Light Bulbs](https://leetcode.com/problems/toggle-light-bulbs/) | 🟢 Easy | Parity toggle | O(n) | O(1) | [Code](./3842-toggle-light-bulbs/) |
| 3872 | [Longest Arithmetic Sequence After Changing At Most One Element](https://leetcode.com/problems/longest-arithmetic-sequence-after-changing-at-most-one-element/) | 🟡 Medium | Prefix and suffix run lengths | O(n) | O(n) | [Code](./3872-longest-arithmetic-sequence-after-changing-at-most-one-element/) |
| 3884 | [First Matching Character From Both Ends](https://leetcode.com/problems/first-matching-character-from-both-ends/) | 🟢 Easy | Two pointers from both ends | O(n) | O(1) | [Code](./3884-first-matching-character-from-both-ends/) |
| 3894 | [Traffic Signal Color](https://leetcode.com/problems/traffic-signal-color/) | 🟢 Easy | Conditionals | O(1) | O(1) | [Code](./3894-traffic-signal-color/) |
| 3922 | [Minimum Flips to Make Binary String Coherent](https://leetcode.com/problems/minimum-flips-to-make-binary-string-coherent/) | 🟡 Medium | Counting, case analysis | O(n) | O(1) | [Code](./3922-minimum-flips-to-make-binary-string-coherent/) |
| 3934 | [Smallest Unique Subarray](https://leetcode.com/problems/smallest-unique-subarray/) | 🔴 Hard | Binary search on length, rolling hash | O(n log n) | O(n) | [Code](./3934-smallest-unique-subarray/) |
| 3946 | [Maximum Number of Items From Sale I](https://leetcode.com/problems/maximum-number-of-items-from-sale-i/) | 🟡 Medium | 0/1 knapsack DP | O(n² + n·b)⁴ | O(b) | [Code](./3946-maximum-number-of-items-from-sale-i/) |
| 3947 | [Maximum Number of Items From Sale II](https://leetcode.com/problems/maximum-number-of-items-from-sale-ii/) | 🟡 Medium | Divisor-count sieve, sorting, greedy | O(n log n) | O(n) | [Code](./3947-maximum-number-of-items-from-sale-ii/) |
| 3964 | [Minimum Lights to Illuminate a Road](https://leetcode.com/problems/minimum-lights-to-illuminate-a-road/) | 🟡 Medium | Difference array, greedy fill of gaps | O(n) | O(n) | [Code](./3964-minimum-lights-to-illuminate-a-road/) |
| 3983 | [Subsequence After One Replacement](https://leetcode.com/problems/subsequence-after-one-replacement/) | 🟡 Medium | Two running match pointers | O(m)⁶ | O(1) | [Code](./3983-subsequence-after-one-replacement/) |
 
<sub>¹ The folder is named `0002-…` after its position in a LeetCode study list. The official problem number is 150.<br>
² Space comes from the sort's recursion stack. No extra array is allocated.<br>
³ `n` is the array length, `x` the subarray length and `k` the number of subarrays.<br>
⁴ `n` is the input size. `p` is the number of pairs or edges, `m` the number of groups (1203) or tasks (1882), `e` the number of dependencies, `M` the binary-search range (2·10⁹), `q` the number of requests, `r` the number of restrictions and `b` the budget. Union-Find uses path compression, so each `find` is close to constant time.<br>
⁵ Counts `BigInteger` operations. Each one costs more than a constant-time `int` operation.<br>
⁶ `n` is the input length. `w` is the number of words (1961), `m` the second string length (2060, 2301, 3983) or grid width, `D` the range of the length difference, `q` the number of operations and `k` the number of mappings.</sub>
 
---
 
## Patterns
 
The same ideas keep coming back. This table maps each pattern to the signal that points to it and to the problems here that use it.
 
| Pattern | Spot it when… | Problems |
|---|---|---|
| **Hash map lookup** | You need a complement, a price or a frequency in O(1). | 1, 1357, 2053, 2295, 3934 |
| **Two pointers, in-place** | An array must be rearranged without extra memory, or you compare from both ends. | 283, 3884 |
| **Stack** | The most recent unresolved item matters, as in postfix expressions, nesting or adjacent removals. | 150, 3561 |
| **Voting / counting** | One value is guaranteed to fill more than half the array. | 169 |
| **Kadane / running DP** | You want the best contiguous run ending at each index. | 53 |
| **Prefix sums, products and parity** | Range queries or subarray counts depend on a running total. | 1352, 1524, 2256, 3500 |
| **Binary search on the answer** | You can test whether a value works, and a larger value never breaks it. | 1201, 3934 |
| **Median** | You minimize total absolute distance to one target value. | 462, 3505 |
| **Math reformulation** | An operation can be rewritten as a simpler equivalent. Incrementing *n − 1* elements is the same as decrementing one. | 319, 453, 3736 |
| **Inclusion–exclusion** | You count items divisible by any of several numbers without double counting. | 1201 |
| **Greedy** | Each choice has an obvious cheapest option, such as a bundle versus buying separately. | 2086, 3545, 3736, 3789, 3947 |
| **Counting and case analysis** | A handful of cases cover every optimal choice, so compute each and keep the best. | 672, 2567, 3732, 3922 |
| **Partition DP** | You split a sequence into *k* segments at minimum total cost. | 2911, 3500, 3505 |
| **Step DP** | Each state depends on a few earlier states plus a transition cost. | 3693, 3041 |
| **Prefix and suffix arrays** | You may change one element and need the runs on both sides of it. | 3738, 3872 |
| **Difference array** | Many ranges are added and you only need the final coverage. | 3964 |
| **Contribution counting** | Summing over all subarrays is easier when you count what each element adds. | 2262 |
| **Grid DP** | A shape at one cell is built from smaller shapes at neighbouring cells. | 2088 |
| **Bitmask DP** | The input is tiny and the state is the set of items already used. | 3530 |
| **Memoized search** | Branching choices reach the same state again and again. | 2060 |
| **Subsequence pointers** | You match one string inside another with a limited number of changes. | 3983 |
| **0/1 knapsack** | Each item is taken at most once under a budget. | 3946 |
| **Graph components** | Allowed swaps or links make groups that can be handled independently. | 1202, 1992, 2076 |
| **Topological sort** | Items must come after the things they depend on. | 1203 |
| **Eulerian path** | You must use every edge exactly once, as when chaining pairs end to start. | 2097 |
| **Heap / priority queue** | You repeatedly need the best available item as the state changes over time. | 1882 |
| **Tree DFS with ancestor state** | A node's answer depends on its ancestors or its subtree. | 3331 |
| **Rolling hash** | You compare many equal-length windows for equality. | 3934 |
| **Ordered multiset** | You need order statistics while a window slides. | 3505 |
| **Class design** | The problem asks for an object whose methods are called many times, so state is kept between calls. | 1352, 1357 |
| **Simulation / enumeration** | The process is spelled out, or brute force is clear and fast enough. | 1844, 1961, 2104, 2124, 2243, 2301, 3360, 3364, 3411, 3842, 3894 |
 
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
 
**2262 · Total Appeal of a String** 🔴
Instead of counting distinct letters in every substring, count how many substrings each letter contributes to. Moving the right end to index `i` adds `i - last[c]` to the running appeal. One pass, O(1) space. [Code →](./2262-total-appeal-of-a-string/)
 
**3530 · Maximum Profit from Valid Topological Order in DAG** 🔴
Each bitmask is a set of already placed nodes, and its bit count gives the next position. A node can be added only when all its prerequisites are in the mask, so the DP visits valid orders only. [Code →](./3530-maximum-profit-from-valid-topological-order-in-dag/)
 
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
 
