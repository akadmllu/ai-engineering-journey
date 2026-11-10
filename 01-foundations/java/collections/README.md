# Java Collections Framework

## Learning Objectives

Build a strong understanding of the Java Collections Framework, from fundamental interfaces to internal implementations, with a focus on intermediate-level and senior Java backend interviews.

By the end of this section, I should be able to:

- Understand the Collections Framework hierarchy and interfaces.
- Select appropriate collection implementations based on requirements.
- Explain internal implementations and data structures.
- Understand time and space complexity of common operations.
- Write efficient Java code using Collections.
- Understand hashing, collision resolution and resizing.
- Explain iteration behaviour and concurrency considerations.
- Answer scenario-based and implementation-oriented interview questions.

## Prerequisites

- Java fundamentals.
- Classes and objects.
- Interfaces and inheritance.
- Generics fundamentals.
- `equals()` and `hashCode()` basics.
- Basic understanding of arrays, linked lists, trees and hashing.

## Topics

### 1. Collections Framework Fundamentals

- Introduction to Collections Framework.
- Collection vs Collections.
- Collection interface hierarchy.
- Iterable and Iterator.
- List, Set, Queue and Deque.
- Map interface and its relationship with Collection.
- Generics and type safety.
- Choosing the appropriate collection.

### 2. List Implementations

- ArrayList
  - Internal implementation using dynamic arrays.
  - Initial capacity and resizing.
  - Adding, retrieving and removing elements.
  - Time complexity of operations.
- LinkedList
  - Doubly linked list implementation.
  - Node structure.
  - Insertion and deletion.
  - Performance comparison with ArrayList.
- Vector and Stack.
- ArrayList vs LinkedList.
- List-specific methods and behaviours.

### 3. Set Implementations

- HashSet
  - Internal implementation using HashMap.
  - Duplicate detection.
  - `equals()` and `hashCode()`.
- LinkedHashSet
  - Insertion-order preservation.
- TreeSet
  - Internal tree-based implementation.
  - Natural ordering and Comparator.
  - NavigableSet.
- HashSet vs LinkedHashSet vs TreeSet.

### 4. Map Implementations

- Map interface and its methods.
- HashMap
  - Internal structure.
  - Hashing and hash spreading.
  - Bucket index calculation.
  - Collision handling.
  - Linked list and red-black tree bins.
  - Treeification and untreeification thresholds.
  - Capacity and load factor.
  - Resizing and rehashing.
  - `equals()` and `hashCode()` contract.
  - Null keys and null values.
  - Iteration and fail-fast behaviour.
  - Time complexity and performance.
- LinkedHashMap
  - Insertion-order and access-order.
  - LRU cache implementation.
- TreeMap
  - Red-black tree implementation.
  - Sorting and navigation operations.
- Hashtable.
- HashMap vs Hashtable vs ConcurrentHashMap.
- HashMap vs LinkedHashMap vs TreeMap.

### 5. Queue and Deque

- Queue interface.
- Deque interface.
- PriorityQueue.
  - Internal heap implementation.
  - Natural ordering and Comparator.
- ArrayDeque.
- LinkedList as Queue and Deque.
- BlockingQueue introduction.
- Choosing between Queue implementations.

### 6. Iteration and Collection Behaviour

- Iterator.
- ListIterator.
- Enhanced for loop.
- Fail-fast vs fail-safe terminology and actual iterator behaviour.
- ConcurrentModificationException.
- Structural modification.
- remove() vs Iterator.remove().
- Spliterator.
- forEach().

### 7. Sorting and Comparison

- Comparable interface.
- Comparator interface.
- compareTo() vs compare().
- Custom sorting.
- Multiple-field sorting.
- Consistency with equals().
- Sorting collections and maps.

### 8. Collection Utilities and Advanced Concepts

- Collections utility class.
- Arrays utility class.
- Unmodifiable collections.
- Immutable collections.
- `List.of()`, `Set.of()` and `Map.of()`.
- `copyOf()` methods.
- Synchronized collections.
- Concurrent collections overview.
- ConcurrentHashMap introduction.
- WeakHashMap and IdentityHashMap.
- EnumSet and EnumMap.

### 9. Performance and Implementation Comparison

- Time complexity of common operations.
- Space complexity and memory overhead.
- Array-based vs linked-node-based structures.
- Hash-based vs tree-based structures.
- Ordering guarantees.
- Duplicate handling.
- Thread safety.
- Collection selection based on real-world requirements.

## Practical Exercises

1. Remove duplicates from a List using HashSet.
2. Count element frequencies using HashMap.
3. Find duplicate elements in an array.
4. Implement custom Employee equality and hashing.
5. Sort Employee objects using Comparable and Comparator.
6. Group objects by a property using Map.
7. Implement an LRU cache using LinkedHashMap.
8. Implement a PriorityQueue with custom ordering.
9. Demonstrate HashMap collision behaviour.
10. Demonstrate HashMap resizing and capacity.
11. Demonstrate ConcurrentModificationException.
12. Compare collection performance for different operations.
13. Select suitable collections for real-world backend scenarios.

## Interview Questions

Maintain questions across the following categories:

### Fundamentals
- Difference between Collection and Collections.
- Difference between List, Set, Queue and Map.
- Why is Map not part of the Collection interface hierarchy?
- When would you choose ArrayList over LinkedList?

### Internal Implementations
- How does ArrayList resize internally?
- How does HashMap work internally?
- How does HashMap handle collisions?
- What happens when two keys have the same hashCode?
- How does HashMap decide whether keys are duplicates?
- What is treeification?
- What are capacity and load factor?
- How does HashMap resize?
- How does HashSet work internally?
- How does TreeMap maintain sorted order?

### Behaviour and Performance
- Why should equals() and hashCode() be overridden together?
- What happens when a mutable object is used as a HashMap key?
- Difference between fail-fast and weakly consistent iterators.
- Why is HashMap not thread-safe?
- Difference between HashMap and ConcurrentHashMap.
- When should PriorityQueue be used?
- How would you implement an LRU cache?

### Scenario-Based Questions
- Which collection would you use to maintain insertion order?
- Which collection would you use for unique sorted elements?
- How would you efficiently maintain element frequencies?
- Which collection would you use for a priority-based task scheduler?
- How would you design a simple in-memory cache?

## Revision Notes

Maintain concise notes covering:

- Collection hierarchy.
- Internal data structures.
- Important implementation details.
- Time and space complexity.
- Differences between collection implementations.
- Java version-specific behaviour.
- Important API methods.
- Common interview traps.
- Practical code examples.
- Mistakes identified during knowledge checks.

## Completion Criteria

A topic is considered complete only when:

1. The concept is understood.
2. Internal implementation is understood where applicable.
3. Time and space complexity can be explained.
4. Practical Java code can be written independently.
5. Relevant interview questions can be answered.
6. Trade-offs between alternative implementations can be explained.
7. Scenario-based collection selection can be handled confidently.

The entire Collections section is complete when all major implementations have been studied and an intermediate-level interview assessment has been passed.

## Progress

- **Status:** In Progress
- **Target Level:** Intermediate Java Interview Readiness
- **Daily Commitment:** Part of the 2-hour Java preparation schedule.
- **Current Approach:** Quick revision of familiar fundamentals, followed by deeper implementation-focused learning.

### Previously Studied

- Collection Framework fundamentals.
- List, Set, Queue and Map concepts.
- Collection and Map API methods.
- `toArray()` methods.
- Basic collection selection.
- HashMap capacity and load factor introduction.
- HashMap resizing and treeification introduction.

### Currently Revising

- HashMap internals.
- Hashing and collision handling.
- `hashCode()` vs `equals()`.
- Linked list vs red-black tree bins.
- Treeification and untreeification thresholds.
- Bucket index calculation.

### Pending

- Complete HashMap internals and assessment.
- ArrayList and LinkedList internals.
- HashSet, LinkedHashSet and TreeSet.
- LinkedHashMap and TreeMap.
- Queue, Deque and PriorityQueue.
- Iterators and fail-fast behaviour.
- Comparable and Comparator.
- Concurrent collections.
- Practical exercises.
- Final interview assessment.

### Preparation Rules

- Start with fundamentals, but move quickly through familiar concepts.
- Focus on internal implementation details.
- Use practical Java examples.
- Ask one interview question at a time.
- Evaluate reasoning, not just the selected answer.
- Do not mark a topic complete until understanding is demonstrated.
- Maintain continuity and update progress as topics are completed.