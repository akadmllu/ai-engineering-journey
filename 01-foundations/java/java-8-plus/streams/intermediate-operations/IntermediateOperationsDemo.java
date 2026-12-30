
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class IntermediateOperationsDemo {

    public static void main(String[] args) {

        List<String> employees = Arrays.asList(
                "Amit", "Rahul", "Priya", "Sneha", "Ankit"
        );

        // =========================================================
        // 1. filter()
        // =========================================================

        // INTERMEDIATE operation.
        //
        // Accepts Predicate<T>.
        // Predicate<T> has the method: boolean test(T t).
        //
        // Evaluates each element against the supplied condition.
        // Retains only elements for which the condition returns true.
        //
        // Returns Stream<T>.
        //
        // Here:
        // Retain names that start with "A" AND have length greater than 4.

        employees.stream()
                .filter(name -> name.startsWith("A") && name.length() > 4)
                .forEach(System.out::println);


        // =========================================================
        // 2. map()
        // =========================================================

        // INTERMEDIATE operation.
        //
        // Accepts Function<T, R>.
        // Function<T, R> has the method: R apply(T t).
        //
        // Transforms each input element into another value.
        // Usually performs a one-to-one transformation.
        //
        // Returns Stream<R>.
        //
        // The output type can be different from the input type.

        // Example 1:
        // Input  : Stream<String>
        // Output : Stream<String>
        // Converts every employee name to uppercase.

        employees.stream()
                .map(String::toUpperCase)
                .forEach(System.out::println);

        // Example 2:
        // Converts every employee name to lowercase.

        employees.stream()
                .map(String::toLowerCase)
                .forEach(System.out::println);

        // Example 3:
        // Input  : Stream<String>
        // Output : Stream<Integer>
        // Converts every employee name into its length.

        employees.stream()
                .map(String::length)
                .forEach(System.out::println);


        // =========================================================
        // 3. flatMap()
        // =========================================================

        // INTERMEDIATE operation.
        //
        // Accepts a Function that converts each element into a Stream.
        //
        // Unlike map(), which produces one mapped result per input,
        // flatMap() flattens the resulting Streams into one Stream.
        //
        // Useful when processing nested Collections.
        //
        // Returns Stream<R>.

        List<List<String>> employeeSkills = Arrays.asList(
                Arrays.asList("Java", "Spring Boot"),
                Arrays.asList("Python", "Django"),
                Arrays.asList("React", "JavaScript")
        );

        // Before flatMap():
        // Stream<List<String>>
        //
        // After flatMap():
        // Stream<String>
        //
        // List::stream converts each inner List into a Stream.
        // flatMap() combines all those inner Streams into one Stream.

        employeeSkills.stream()
                .flatMap(List::stream)
                .forEach(System.out::println);


        // =========================================================
        // 4. distinct()
        // =========================================================

        // INTERMEDIATE operation.
        //
        // Removes duplicate elements from the Stream.
        // Uses equals() to determine whether elements are equal.
        //
        // Returns Stream<T>.
        //
        // For ordered Streams, encounter order is preserved.
        //
        // For custom objects, equals() and hashCode() should be
        // implemented correctly when logical equality is required.

        List<Integer> numbers = Arrays.asList(
                10, 20, 10, 30, 20, 40, 30, 50
        );

        numbers.stream()
                .distinct()
                .forEach(System.out::println);


        // =========================================================
        // 5. sorted()
        // =========================================================

        // INTERMEDIATE operation.
        //
        // Sorts Stream elements.
        //
        // sorted() uses natural ordering.
        // Elements must support Comparable.
        //
        // Returns Stream<T>.
        //
        // For custom ordering, use sorted(Comparator).

        // Ascending order using natural ordering.

        numbers.stream()
                .sorted()
                .forEach(System.out::println);

        // Descending order using Comparator.reverseOrder().

        numbers.stream()
                .sorted(Comparator.reverseOrder())
                .forEach(System.out::println);

        // Combining distinct() and sorted():
        // First removes duplicates, then sorts in descending order.

        numbers.stream()
                .distinct()
                .sorted(Comparator.reverseOrder())
                .forEach(System.out::println);


        // =========================================================
        // 6. limit()
        // =========================================================

        // INTERMEDIATE operation.
        //
        // Retains only the first n elements from the Stream.
        //
        // Returns Stream<T>.
        //
        // It is a short-circuiting stateful intermediate operation:
        // it does not need to consume the entire source when enough
        // elements have been obtained.

        // Retains only the first 3 elements.

        numbers.stream()
                .limit(3)
                .forEach(System.out::println);


        // =========================================================
        // 7. skip()
        // =========================================================

        // INTERMEDIATE operation.
        //
        // Skips the first n elements from the Stream.
        //
        // Returns Stream<T>.
        //
        // Here:
        // 1. distinct() removes duplicates.
        // 2. sorted() sorts the remaining numbers in ascending order.
        // 3. skip(2) skips the first two sorted numbers.

        numbers.stream()
                .distinct()
                .sorted()
                .skip(2)
                .forEach(System.out::println);

    }
}
