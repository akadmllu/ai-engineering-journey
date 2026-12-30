
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class StreamBasicsDemo {

    public static void main(String[] args) {

        // =========================================================
        // 1. STREAM SOURCE AND CREATION
        // =========================================================

        // A Collection stores and manages data.
        // A Stream processes data from a source.
        //
        // Stream does not store elements itself.
        // It provides a pipeline to process elements from a source.

        List<String> employees = Arrays.asList(
                "Amit", "Rahul", "Priya", "Sneha", "Ankit"
        );

        // stream()
        // Creates a sequential Stream from the Collection.
        // Returns Stream<String> in this example.

        Stream<String> employeeStream = employees.stream();

        System.out.println("Stream created");

        // =========================================================
        // 2. STREAM EXECUTION AND TERMINAL OPERATION
        // =========================================================

        // forEach()
        // TERMINAL operation.
        //
        // Accepts Consumer<T>.
        // Consumer<T> has the method: void accept(T t).
        //
        // Performs the given action for each element.
        // Returns void.
        //
        // IMPORTANT:
        // Creating a Stream does not immediately process its elements.
        // A terminal operation triggers the execution of the pipeline.

        employeeStream.forEach(System.out::println);

        System.out.println("Stream processed");

        // =========================================================
        // 3. STREAM REUSE
        // =========================================================

        // IMPORTANT:
        // A Stream is intended to be used only once.
        //
        // Once a terminal operation has been executed,
        // the Stream is considered consumed.
        //
        // Attempting to reuse employeeStream can throw
        // IllegalStateException.

        // employeeStream.forEach(System.out::println);

        // If you want to process the same Collection again,
        // create a new Stream from the original source.

        employees.stream().forEach(System.out::println);

    }
}
