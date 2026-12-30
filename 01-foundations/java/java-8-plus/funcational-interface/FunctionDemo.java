
import java.util.function.BiFunction;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.UnaryOperator;

public class FunctionDemo {

    public static void main(String[] args) {

        // Function<T, R>: accepts one input of type T and returns a result of type R.

        Function<String, Integer> nameLength = name -> name.length();

        Function<Integer, Integer> monthlySalary = ctc -> ctc / 12;

        Function<String, String> toUpperCase = name -> name.toUpperCase();

        Function<String, String> addSuffix = name -> name + " EMPLOYEE";

        Function<Integer, Integer> addFive = n -> n + 5;

        Function<Integer, Integer> multiplyByTwo = n -> n * 2;

        // Function chaining

        // andThen(): execute the current Function first,
        // then execute the supplied Function.
        Function<String, String> employeeName1 = toUpperCase.andThen(addSuffix);

        // compose(): execute the supplied Function first,
        // then execute the current Function.
        Function<String, String> employeeName2 = addSuffix.compose(toUpperCase);

        // First add 5, then multiply the result by 2.
        Function<Integer, Integer> chainedCalculation = addFive.andThen(multiplyByTwo);

        // BiFunction<T, U, R>: accepts two inputs and returns a result.
        BiFunction<Integer, Integer, Integer> add = (a, b) -> a + b;

        // UnaryOperator<T> extends Function<T, T>.
        // Accepts one input and returns the same data type.
        UnaryOperator<Integer> square = n -> n * n;

        // BinaryOperator<T> extends BiFunction<T, T, T>.
        // Accepts two inputs of the same type and returns that same type.
        BinaryOperator<Integer> addBinaryOperator = (a, b) -> a + b;

        // Executing the Functions
        System.out.println(nameLength.apply("Amit")); // 4
        System.out.println(monthlySalary.apply(300000)); // 25000
        System.out.println(employeeName1.apply("amit")); // AMIT EMPLOYEE
        System.out.println(employeeName2.apply("amit")); // AMIT EMPLOYEE
        System.out.println(chainedCalculation.apply(10)); // 30
        System.out.println(add.apply(10, 10)); // 20
        System.out.println(square.apply(4)); // 16
        System.out.println(addBinaryOperator.apply(5, 10)); // 15
    }
}
