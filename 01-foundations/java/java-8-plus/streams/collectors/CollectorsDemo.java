
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class CollectorsDemo {

    public static void main(String[] args) {

        // =========================================================
        // 1. COLLECTOR FUNDAMENTALS
        // =========================================================

        // collect()
        // TERMINAL operation.
        //
        // Collects elements from a Stream into a result such as
        // a List, Set, Map, or another data structure.
        //
        // Collectors is a utility class that provides ready-made
        // Collector implementations.
        //
        // Unlike forEach(), which performs an action on each element,
        // collect() gathers the processed elements into a result.

        List<String> names = Arrays.asList(
                "Amit", "Rahul", "Amit", "Priya", "Rahul", "Sneha"
        );


        // =========================================================
        // 2. Collectors.toList()
        // =========================================================

        // Collects Stream elements into a List.
        //
        // Duplicate elements are retained.
        // Encounter order is preserved for an ordered Stream.
        //
        // Returns List<T>.

        List<String> longNames = names.stream()
                .filter(name -> name.length() > 4)
                .collect(Collectors.toList());

        System.out.println(longNames);


        // =========================================================
        // 3. Collectors.toSet()
        // =========================================================

        // Collects Stream elements into a Set.
        //
        // Duplicate elements are removed.
        // Do not rely on a particular iteration order when using
        // Collectors.toSet().
        //
        // Returns Set<T>.

        Set<String> uniqueNames = names.stream()
                .collect(Collectors.toSet());

        System.out.println(uniqueNames);


        // =========================================================
        // 4. Collectors.joining()
        // =========================================================

        // Joins Stream<String> elements into one String.
        //
        // joining() has overloads that accept:
        //
        // 1. No arguments:
        //    Joins elements without a delimiter.
        //
        // 2. Delimiter:
        //    Separates elements using the supplied delimiter.
        //
        // 3. Delimiter, prefix, suffix:
        //    Adds a prefix and suffix around the joined result.
        //
        // Returns String.

        // Join names longer than 4 characters using "|".

        String joinedNames = names.stream()
                .filter(name -> name.length() > 4)
                .collect(Collectors.joining("|"));

        System.out.println(joinedNames);

        // Additional joining examples:

        // System.out.println(names.stream().collect(Collectors.joining()));
        // System.out.println(names.stream().collect(Collectors.joining(", ")));
        // System.out.println(names.stream().collect(Collectors.joining(", ", "[", "]")));


        // =========================================================
        // 5. COLLECTOR EXAMPLES WITH NUMBERS
        // =========================================================

        List<Integer> numbers = Arrays.asList(
                10, 15, 20, 25, 30, 35, 40
        );

        // Collect numbers greater than 20 into a List.

        List<Integer> numbersGreaterThan20 = numbers.stream()
                .filter(n -> n > 20)
                .collect(Collectors.toList());

        System.out.println(numbersGreaterThan20);


        // =========================================================
        // 6. EMPLOYEE DATA
        // =========================================================

        // Employee.java is maintained separately.
        // It should provide getName() and getDepartment() methods.

        List<Employee> employees = Arrays.asList(
                new Employee("Amit", "IT"),
                new Employee("Rahul", "IT"),
                new Employee("Priya", "HR"),
                new Employee("Ankit", "HR"),
                new Employee("Sneha", "Finance"),
                new Employee("Amit", "HR")
        );


        // =========================================================
        // 7. Collectors.groupingBy()
        // =========================================================

        // Groups elements based on a classifier function.
        //
        // Signature:
        // groupingBy(Function<? super T, ? extends K> classifier)
        //
        // The classifier determines the Map key.
        //
        // When no downstream Collector is supplied, each key maps
        // to a List of matching elements.
        //
        // Returns Map<K, List<T>>.
        //
        // Here:
        // Key   = Department
        // Value = List of Employees belonging to that department.
        //
        // Employees in the same department are collected together.

        Map<String, List<Employee>> employeesByDepartment =
                employees.stream()
                        .collect(Collectors.groupingBy(Employee::getDepartment));

        System.out.println(employeesByDepartment);


        // =========================================================
        // 8. Collectors.partitioningBy()
        // =========================================================

        // Divides elements into exactly two groups based on a Predicate.
        //
        // Group 1: Elements for which the condition is true.
        // Group 2: Elements for which the condition is false.
        //
        // Returns Map<Boolean, List<T>> when no downstream Collector
        // is supplied.
        //
        // Unlike groupingBy(), partitioningBy() always creates
        // the true and false partitions.

        Map<Boolean, List<Integer>> evenOddPartition = numbers.stream()
                .collect(Collectors.partitioningBy(n -> n % 2 == 0));

        System.out.println(evenOddPartition);


        // =========================================================
        // 9. Collectors.counting()
        // =========================================================

        // counting() is a downstream Collector.
        //
        // Counts the number of elements passed to it.
        // Returns Long.
        //
        // It is commonly combined with groupingBy() to count
        // the number of elements in each group.
        //
        // Here:
        // 1. Employees are grouped by department.
        // 2. counting() counts employees in each department.
        //
        // Result: Map<String, Long>

        Map<String, Long> employeeCountByDepartment =
                employees.stream()
                        .collect(Collectors.groupingBy(
                                Employee::getDepartment,
                                Collectors.counting()
                        ));

        System.out.println(employeeCountByDepartment);


        // =========================================================
        // 10. FILTER + GROUPING + COUNTING
        // =========================================================

        // Demonstrates combining multiple Stream operations
        // and downstream Collectors.
        //
        // Pipeline:
        // 1. filter() retains employees whose names have length > 4.
        // 2. groupingBy() groups the remaining employees by department.
        // 3. counting() counts employees in each department.
        //
        // Result: Map<String, Long>

        Map<String, Long> employeeCountWithLongNames =
                employees.stream()
                        .filter(e -> e.getName().length() > 4)
                        .collect(Collectors.groupingBy(
                                Employee::getDepartment,
                                Collectors.counting()
                        ));

        System.out.println(employeeCountWithLongNames);


        // =========================================================
        // 11. Collectors.mapping()
        // =========================================================

        // mapping() is a downstream Collector.
        //
        // It transforms each element before passing it to
        // another downstream Collector.
        //
        // Signature:
        // mapping(Function<? super T, ? extends U> mapper,
        //         Collector<? super U, A, R> downstream)
        //
        // Here:
        // 1. groupingBy() groups employees by department.
        // 2. mapping() converts each Employee into its name.
        // 3. toList() collects those names into a List.
        //
        // Result:
        // Map<String, List<String>>
        //
        // Key   = Department
        // Value = List of employee names.

        Map<String, List<String>> employeeNamesByDepartment =
                employees.stream()
                        .collect(Collectors.groupingBy(
                                Employee::getDepartment,
                                Collectors.mapping(
                                        Employee::getName,
                                        Collectors.toList()
                                )
                        ));

        System.out.println(employeeNamesByDepartment);


        // =========================================================
        // 12. Collectors.toMap()
        // =========================================================

        // Collects Stream elements into a Map.
        //
        // Basic two-argument version:
        //
        // toMap(keyMapper, valueMapper)
        //
        // keyMapper:
        // Determines the Map key.
        //
        // valueMapper:
        // Determines the Map value.
        //
        // Returns Map<K, U>.
        //
        // IMPORTANT:
        // If two elements produce the same key, the two-argument
        // version throws IllegalStateException.
        //
        // A third argument (mergeFunction) can be supplied to
        // resolve duplicate keys.

        // Three-argument version:
        //
        // toMap(keyMapper, valueMapper, mergeFunction)
        //
        // mergeFunction:
        // Decides what to do when duplicate keys are encountered.
        //
        // Here:
        // Key   = Employee name
        // Value = Department
        //
        // Since Amit appears in both IT and HR, the merge function
        // combines the two department values into one String.
        //
        // Result:
        // Amit = IT, HR

        Map<String, String> departmentsByEmployeeName =
                employees.stream()
                        .collect(Collectors.toMap(
                                Employee::getName,
                                Employee::getDepartment,
                                (existing, replacement) ->
                                        existing + ", " + replacement
                        ));

        System.out.println(departmentsByEmployeeName);

        // Other possible merge strategies:
        //
        // Keep the existing value:
        // (existing, replacement) -> existing
        //
        // Keep the replacement value:
        // (existing, replacement) -> replacement
        //
        // Combine both values:
        // (existing, replacement) -> existing + ", " + replacement

    }
}
