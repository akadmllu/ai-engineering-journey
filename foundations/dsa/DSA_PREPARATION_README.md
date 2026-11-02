# DSA Interview Preparation Roadmap

## Goal

Build durable problem-solving skill for product-company and MANGA-level software engineering interviews. Focus on understanding patterns, explaining trade-offs, implementing clean solutions, and revisiting weak areas. Do not move on just to increase topic count.

## How we will study

For each topic:

1. Understand the brute-force approach and its complexity.
2. Identify the bottleneck and derive the improved approach.
3. Trace the algorithm on normal, boundary, and duplicate cases.
4. Implement it in Java and explain the code.
5. Compare time and space trade-offs.
6. Revisit missed or slow problems before advancing.

A topic is considered reasonably solid when Amit can explain the invariant/core idea, implement a standard problem without step-by-step prompting, analyze complexity, and handle at least one meaningful edge case. This is a working checkpoint, not a permanent claim of mastery.

## Syllabus and current status

Status key: `Not started` · `In progress` · `Review` · `Comfortable`

| # | Topic | Key ideas and representative patterns | Status |
|---|---|---|---|
| 1 | Arrays and hashing | Traversal, frequency maps, sets, Two Sum, prefix sums, subarray sums, duplicates | **In progress: Prefix sums and subarray sums** |
| 2 | Two pointers | Opposite-direction pointers, same-direction/read-write pointers, sorted pair problems, deduplication | Not started |
| 3 | Sliding window | Fixed and variable windows, frequency tracking, longest/shortest subarray or substring | Not started |
| 4 | Prefix sums and difference arrays | Range sums, subarray sum counting, prefix/suffix accumulation, 2D prefix sums | Not started |
| 5 | Sorting and searching | Sorting trade-offs, binary search templates, lower/upper bound, answer-space search | Not started |
| 6 | Linked lists | Reversal, fast/slow pointers, cycle detection, merging, dummy nodes | Not started |
| 7 | Stacks and queues | Monotonic stack/queue, parentheses, next greater element, BFS queue use | Not started |
| 8 | Trees and BSTs | DFS traversals, BFS/level order, recursion, height/diameter, BST invariants, LCA | Not started |
| 9 | Heaps and priority queues | Top K, K-way merge, streaming median, scheduling | Not started |
| 10 | Intervals | Merge, insert, overlap detection, meeting rooms, sweep line | Not started |
| 11 | Recursion and backtracking | Decision trees, subsets, permutations, combinations, pruning, constraint search | Not started |
| 12 | Graph fundamentals | Representations, BFS/DFS, connected components, grids, cycle detection | Not started |
| 13 | Graph ordering and connectivity | Topological sort, course scheduling, Union-Find / DSU, minimum spanning tree basics | Not started |
| 14 | Shortest paths | BFS for unweighted graphs, Dijkstra, Bellman-Ford concepts, path reconstruction | Not started |
| 15 | Greedy algorithms | Exchange reasoning, sorting-based choices, intervals, heaps, counterexample testing | Not started |
| 16 | Dynamic programming | State definition, recurrence, base cases, memoization, tabulation, space optimization | Not started |
| 17 | Tries | Prefix search, word dictionary, bitwise trie basics | Not started |
| 18 | Bit manipulation | Masks, shifts, XOR properties, set-bit operations, common bit tricks | Not started |
| 19 | Advanced review and mixed practice | Pattern selection, timed problems, explaining trade-offs, mock interview sets | Not started |

## Completed unit: Two Sum variants

### Practised and implemented

- Brute force for one pair of original 0-based indices: O(n^2) time, O(1) extra space.
- One-pass HashMap for one pair of original 0-based indices: O(n) average time, O(n) space.
- HashSet version returning whether any pair exists.
- HashSet version returning one pair of values with `Optional<int[]>` for the no-result case.
- All unique value pairs, canonicalized so pair order does not create duplicates.
- All index pairs using value-to-list-of-prior-indices mapping: O(n + k), where k is the output pair count.
- Count all index pairs using complement frequencies.
- Count distinct value pairs by reusing the unique-pairs method.
- Traced duplicate values `[3, 3]`, negative values, and a larger duplicate-heavy input.
- Reviewed two pointers on already-sorted input (1-based positions).

### Trade-off recorded

Sorting an unsorted array while preserving original indices is possible by carrying each value with its original index. It is not needed for the standard unsorted Two Sum problem: the HashMap solution is simpler and O(n) average, while sort-and-scan takes O(n log n) and needs the index metadata. Skip implementing this unless an interviewer asks for it or there is a reason to sort.

### Code/documentation cleanup to remember

- Keep method comments precise: distinguish value pairs from index pairs, and describe `Optional.empty()` accurately.
- HashSet iteration order is unspecified; do not promise a particular output ordering.
- Pair counts can exceed `int`; use `long` when constraints warrant it.
- If inputs can use the full `int` range, widen arithmetic before subtraction/addition to avoid overflow; if constraints prevent overflow, `int` is fine.

Two Sum is complete for this study pass. Revisit it later through spaced review; do not hold up the rest of Arrays and Hashing for less common variants such as streaming or 3Sum.

## Progress log

| Date | Topic / problem | Outcome and remaining weakness |
|---|---|---|
| 2026-10-07 | Two Sum variants | Implemented and reasoned through one-pair, boolean, values, unique value pairs, all index pairs, and pair-count variants. Sorted-input two pointers reviewed. Chose not to implement sort-and-preserve-indices for unsorted input because it is inferior for the standard contract. Two Sum is complete; next: Prefix sums and subarray sums within Arrays and Hashing. |
## Session notes

- Language: Java.
- Practice files live under `ai-engineering-journey/foundations/dsa` in the user's training repository.
- Current examples use standalone classes without a package declaration when run from that directory.
- Keep explanations interactive: let Amit derive the approach and code before showing a full solution, unless he asks for one.
- Update this README when a topic status changes, a useful weakness is found, or the study sequence changes.




