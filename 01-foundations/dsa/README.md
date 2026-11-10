# Data Structures and Algorithms — Interview Preparation

## 1. Learning Objectives

Build strong problem-solving skills for Senior Software Engineer interviews at product-based companies, including MANGA-level organizations.

The focus is on:

- Understanding DSA concepts and internal working.
- Recognizing common problem-solving patterns.
- Deriving optimized solutions rather than memorizing them.
- Writing clean and efficient Java code.
- Analysing time and space complexity.
- Explaining solutions confidently during interviews.

We prioritize understanding over problem count.

## 2. Prerequisites

| Requirement | Details |
|---|---|
| Programming language | Java |
| Experience level | Approximately 8 years of Java backend development |
| Target proficiency | Intermediate DSA |
| Daily commitment | 2 hours |
| Target duration | 16 weeks |
| Target problem count | 150–180 curated problems |
| Total study time | Approximately 224 hours |

The 16-week duration is a target, not a deadline. The pace will be adjusted based on demonstrated understanding.

### Learning Methodology

Every problem will follow this approach:

1. Understand the problem statement and constraints.
2. Develop a brute-force solution.
3. Analyse time and space complexity.
4. Identify the bottleneck.
5. Derive an optimized solution.
6. Implement the solution in Java.
7. Perform dry runs.
8. Test normal, boundary, duplicate and other relevant edge cases.
9. Explain the solution as if answering an interviewer.
10. Record mistakes and revisit weak areas.

Solutions should be derived and understood rather than memorized.

## 3. Topics

### Complete DSA Syllabus

| # | Topic | Key Concepts | Status |
|---|---|---|---|
| 1 | Arrays and Strings | Traversal, indexing, sorting, matrix problems | In Progress |
| 2 | HashMaps and Sets | Frequency maps, lookup, duplicates, hashing | Review |
| 3 | Prefix Sums | Running sum, prefix arrays, range sums, subarray sums | In Progress |
| 4 | Two Pointers | Opposite-direction and same-direction pointers | Not Started |
| 5 | Sliding Window | Fixed and variable windows | Not Started |
| 6 | Sorting and Binary Search | Sorting trade-offs, binary search, lower/upper bounds, answer-space search | Not Started |
| 7 | Linked Lists | Reversal, fast/slow pointers, cycle detection, merging | Not Started |
| 8 | Stacks and Queues | Stack, Queue, Deque, monotonic structures | Not Started |
| 9 | Recursion and Backtracking | Call stack, decision trees, subsets, permutations, pruning | Not Started |
| 10 | Trees and BSTs | DFS, BFS, traversals, height, diameter, LCA | Not Started |
| 11 | Heaps and Priority Queues | Min/Max Heap, Top K, K-way merge | Not Started |
| 12 | Graphs | BFS, DFS, connected components, cycle detection | Not Started |
| 13 | Advanced Graph Algorithms | Topological sorting, Union-Find, shortest paths, MST basics | Not Started |
| 14 | Greedy Algorithms | Sorting-based choices, scheduling, exchange reasoning | Not Started |
| 15 | Intervals | Merge, insert, overlaps, meeting rooms | Not Started |
| 16 | Dynamic Programming | State, recurrence, memoization, tabulation, 1D/2D DP, knapsack | Not Started |
| 17 | Tries | Prefix search, word dictionary | Not Started |
| 18 | Bit Manipulation | Masks, shifts, XOR, set-bit operations | Not Started |
| 19 | Mixed Interview Practice | Pattern selection, timed problems, mock interviews | Not Started |

### Sixteen-Week Roadmap

**Phase 1 — Core Foundations**

| Week | Focus |
|---|---|
| 1 | Arrays, Prefix Sums and Subarray Sums |
| 2 | HashMaps, Sets, Two Pointers and Sliding Window |
| 3 | Sorting, Binary Search and Matrix Problems |
| 4 | Linked Lists |

**Phase 2 — Data Structures and Recursion**

| Week | Focus |
|---|---|
| 5 | Stacks, Queues and Monotonic Structures |
| 6 | Recursion and Backtracking Fundamentals |
| 7 | Binary Trees and BSTs |
| 8 | Heaps and Priority Queues |

**Phase 3 — Advanced Problem-Solving Patterns**

| Week | Focus |
|---|---|
| 9 | Graph Fundamentals: BFS, DFS and Cycle Detection |
| 10 | Topological Sorting, Union-Find and Shortest Paths |
| 11 | Greedy Algorithms and Intervals |
| 12 | Backtracking Practice and Advanced Variations |

**Phase 4 — Dynamic Programming and Interview Readiness**

| Week | Focus |
|---|---|
| 13 | DP Fundamentals and 1D DP |
| 14 | 2D DP, Knapsack and Subsequences |
| 15 | Bit Manipulation, Tries and Mixed Problems |
| 16 | Revision, Timed Assessments and Mock Interviews |

The roadmap is flexible. Topics may take longer when additional practice is needed.

## 4. Practical Exercises

### Daily Study Structure

| Activity | Duration |
|---|---:|
| Concept learning | 20 minutes |
| Problem solving | 70 minutes |
| Revision | 20 minutes |
| Interview explanation | 10 minutes |
| **Total** | **120 minutes** |

### Weekly Schedule

| Day | Focus |
|---|---|
| Monday | New concepts and guided problems |
| Tuesday | Problem solving |
| Wednesday | New concepts and guided problems |
| Thursday | Problem solving |
| Friday | New concepts and practice |
| Saturday | Independent problem solving |
| Sunday | Revision and assessment |

### Problem-Solving Expectations

For every practical exercise:

- Start with a brute-force approach.
- Identify opportunities for optimization.
- Write the Java implementation independently.
- Analyse complexity.
- Perform dry runs with different inputs.
- Explain the solution in interview format.

The number of problems solved is less important than the ability to solve them independently.

## 5. Interview Questions

Each topic will include interview questions appropriate for Senior Software Engineer roles.

Questions will cover:

1. Fundamental concepts and internal implementation.
2. Time and space complexity.
3. Pattern identification.
4. Brute-force versus optimized approaches.
5. Edge cases and trade-offs.
6. Practical coding problems.
7. Follow-up variations commonly asked in interviews.

### Interview Evaluation

Solutions will be evaluated on:

- Correctness.
- Problem-solving approach.
- Optimization.
- Java implementation quality.
- Complexity analysis.
- Edge-case handling.
- Communication and explanation.

Mock interviews and timed assessments will be introduced as preparation progresses.

## 6. Revision Notes

### Completed Learning — Two Sum Variants

**Practised and implemented:**

- Brute force for one pair of original 0-based indices.
- One-pass HashMap for one pair of original 0-based indices.
- HashSet version returning whether a pair exists.
- HashSet version returning one pair of values using `Optional<int[]>`.
- All unique value pairs with duplicate-pair avoidance.
- All index pairs using value-to-list-of-prior-indices mapping.
- Count all index pairs using complement frequencies.
- Count distinct value pairs.
- Duplicate, negative-number and duplicate-heavy examples.
- Two pointers on already-sorted input with 1-based positions.

**Complexity and trade-offs:**

| Approach | Time Complexity | Extra Space |
|---|---|---|
| Brute force | O(n²) | O(1) |
| One-pass HashMap | O(n) average | O(n) |
| All index pairs | O(n + k) | Depends on stored/output pairs |

**Important observations:**

- HashSet iteration order is unspecified.
- Pair counts may require `long`.
- Arithmetic can overflow if the full `int` range is allowed.
- Sorting an unsorted array for standard Two Sum is unnecessary when a HashMap provides a simpler average O(n) solution.

**Status: Comfortable for this study pass.**

Revisit through spaced revision. Do not hold up the remaining Arrays and Hashing syllabus for uncommon variants.

### Current Learning Focus — Prefix Sums and Subarray Sums

**Previously covered:**

- Running sum.
- Prefix sum array.
- Range sum using prefix sums.

**Currently in progress:**

Counting contiguous subarrays whose sum equals a target K using Prefix Sum and HashMap frequency.

Core relationship:

`prefixSum[i] - prefixSum[j] = K`

Therefore:

`prefixSum[j] = prefixSum[i] - K`

The frequency map stores the number of times each previous prefix sum has appeared.

Important initialization:

`frequency.put(0, 1);`

We must understand why this handles subarrays beginning at index zero.

**Pending understanding checkpoints:**

- Derive the algorithm independently.
- Understand the initial zero prefix.
- Understand lookup-before-insertion ordering.
- Trace duplicate prefix sums.
- Handle negative numbers and zero.
- Implement the Java solution independently.
- Solve a related variation without step-by-step guidance.

**Status: In Progress.**

### Weakness and Revision Tracking

| Topic | Weakness / Observation | Next Action | Status |
|---|---|---|---|
| Prefix Sums | Deriving subarray count using prefix frequency | Continue guided derivation and independent implementation | In Progress |

Update this table as learning progresses.

## 7. Completion Criteria

A topic can be marked **Comfortable** only when the learner can:

- Explain fundamental concepts and core invariants.
- Identify suitable problem-solving patterns.
- Implement standard problems independently.
- Analyse time and space complexity.
- Handle meaningful edge cases.
- Solve related problems without step-by-step prompting.

Reading an explanation or watching a solution is not sufficient to mark a topic complete.

### Topic Status Definitions

| Status | Meaning |
|---|---|
| Not Started | Learning has not started |
| In Progress | Concepts or exercises are currently being learned |
| Review | Initial learning is done, but revision or reinforcement is needed |
| Comfortable | Completion criteria have been demonstrated |

### Interview Readiness Assessment

Preparation will be evaluated across these dimensions:

1. Conceptual understanding.
2. Pattern recognition.
3. Independent problem solving.
4. Java implementation.
5. Time and space complexity analysis.
6. Edge-case handling.
7. Communication and explanation.
8. Performance under time constraints.

Overall interview readiness will be assessed through mixed problems, timed assessments and mock interviews.

## 8. Progress

### Current Overall Progress

| Topic | Status |
|---|---|
| Arrays and Strings | In Progress |
| HashMaps and Sets | Review |
| Prefix Sums | In Progress |
| Remaining topics | Not Started |

### Progress Log

| Date | Topic | Outcome |
|---|---|---|
| 2026-10-07 | Two Sum variants | Practised multiple variants, complexity and trade-offs. Comfortable for this study pass. |
| 2026-11-03 | Preparation roadmap | Agreed on a 16-week steady plan with 2 hours of daily study. |
| Pending | Prefix Sums and Subarray Sums | Continue from existing learning progress. |

Add entries after meaningful learning milestones or assessments.

### Session Notes and Preparation Rules

- Programming language: Java.
- Daily commitment: 2 hours.
- Target duration: 16 weeks.
- Learning must remain interactive.
- Prefer derivation and guided questions over immediately showing complete solutions.
- Preserve previous implementations and completed learning.
- Update this README whenever topic status, milestones, weaknesses or study sequence change.
- Do not schedule learning sessions. The learner will explicitly initiate each session.
- Do not mark a topic complete until understanding has been demonstrated.

**This README is the single source of truth for DSA preparation progress.**