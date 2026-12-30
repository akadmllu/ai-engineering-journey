
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class TerminalOperationsDemo {

    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(
                10, 20, 10, 30, 20, 40, 30, 50
        );

        // =========================================================
        // 1. count()
        // =========================================================

        // TERMINAL operation.
        //
        // Counts the number of elements in the Stream.
        // Returns long, not int.
        //
        // Since it is a terminal operation, it triggers execution
        // of the Stream pipeline.

        // Count distinct numbers.

        System.out.println(
                numbers.stream()
                        .distinct()
                        .count()
        );

        // Count distinct numbers greater than 20.
        //
        // Pipeline:
        // 1. distinct() removes duplicates.
        // 2. filter() retains numbers greater than 20.
        // 3. count() counts the remaining elements.

        System.out.println(
                numbers.stream()
                        .distinct()
                        .filter(n -> n > 20)
                        .count()
        );


        // =========================================================
        // 2. min() and max()
        // =========================================================

        // TERMINAL operations.
        //
        // min() finds the smallest element.
        // max() finds the largest element.
        //
        // Both methods accept a Comparator.
        //
        // Return Optional<T>, because the Stream might be empty.
        // Optional helps represent the possibility that no result exists.

        Optional<Integer> minimum = numbers.stream()
                .distinct()
                .min(Integer::compareTo);

        Optional<Integer> maximum = numbers.stream()
                .distinct()
                .max(Integer::compareTo);

        // orElse(defaultValue)
        // Returns the actual value if present.
        // Otherwise, returns the supplied default value.

        System.out.println(minimum.orElse(0));
        System.out.println(maximum.orElse(0));


        // =========================================================
        // 3. findFirst() and findAny()
        // =========================================================

        // findFirst()
        // TERMINAL operation.
        //
        // Returns the first element in encounter order.
        // Returns Optional<T>.
        //
        // For an ordered Stream, the first element is guaranteed.

        Optional<Integer> first = numbers.stream().findFirst();

        // findAny()
        // TERMINAL operation.
        //
        // Returns any element from the Stream.
        // Returns Optional<T>.
        //
        // It does not guarantee the first element.
        // It can be useful with parallel Streams, where finding
        // any available element may be more efficient.

        Optional<Integer> any = numbers.stream().findAny();

        System.out.println(first.orElse(0));
        System.out.println(any.orElse(0));

        // Example: Find the first number greater than 20.
        //
        // filter() selects matching elements.
        // findFirst() returns the first matching element as Optional.

        Optional<Integer> firstElementGreaterThan20 = numbers.stream()
                .filter(n -> n > 20)
                .findFirst();

        System.out.println(firstElementGreaterThan20.orElse(0));


        // =========================================================
        // 4. anyMatch(), allMatch(), noneMatch()
        // =========================================================

        // These are TERMINAL operations.
        //
        // All three accept Predicate<T>.
        // All three return boolean.
        //
        // They are short-circuiting operations:
        // evaluation can stop as soon as the final answer is known.


        // anyMatch()
        // Returns true if at least one element satisfies the condition.
        //
        // Question: Is there any number greater than 40?

        System.out.println(
                numbers.stream().anyMatch(n -> n > 40)
        );


        // allMatch()
        // Returns true only if every element satisfies the condition.
        //
        // Question: Are all numbers greater than 40?

        System.out.println(
                numbers.stream().allMatch(n -> n > 40)
        );


        // noneMatch()
        // Returns true if no element satisfies the condition.
        //
        // Question: Is there no number less than 10?

        System.out.println(
                numbers.stream().noneMatch(n -> n < 10)
        );


        // =========================================================
        // 5. reduce()
        // =========================================================

        // TERMINAL operation.
        //
        // Combines Stream elements into a single result.
        //
        // The two-argument reduce() method accepts:
        //
        // 1. Identity:
        //    The initial value of the reduction.
        //
        // 2. Accumulator:
        //    A BinaryOperator that combines two values and returns
        //    the accumulated result.
        //
        // Signature:
        // reduce(T identity, BinaryOperator<T> accumulator)
        //
        // Returns the final accumulated value.
        //
        // For parallel reduction, the accumulator should be associative
        // so that combining partial results produces a correct result.

        List<Integer> values = Arrays.asList(1, 2, 3, 4, 5, 6);

        // Calculate the sum of even numbers.
        //
        // Step 1: filter() retains 2, 4, 6.
        // Step 2: reduce() starts with identity value 0.
        // Step 3: Integer::sum adds each element to the accumulated value.
        //
        // Calculation:
        // 0 + 2 = 2
        // 2 + 4 = 6
        // 6 + 6 = 12

        int evenSum = values.stream()
                .filter(n -> n % 2 == 0)
                .reduce(0, Integer::sum);

        // Equivalent lambda expression:
        // .reduce(0, (a, b) -> a + b);
        //
        // Here:
        // a = accumulated result
        // b = current element

        System.out.println(evenSum);

    }
}
