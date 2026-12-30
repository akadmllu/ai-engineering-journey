import java.util.ArrayList;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.function.BiFunction;

public class LambdaDemo {

    public static void main(String[] args) {

        System.out.println("===== 1. LAMBDA SYNTAX =====");

        // Exercise 1: Zero parameters
        // Create a Runnable that prints "Employee processing started".
        Runnable task = () -> System.out.println("Employee processing started");
        task.run();

        // Exercise 2: One parameter
        // Create a Consumer<String> that prints an employee's name.
        Consumer<String> printName = name -> System.out.println("Employee name: " + name);
        printName.accept("Amit");

        // Exercise 3: Multiple parameters
        // Create a BiFunction<Integer, Integer, Integer>
        // that adds two numbers.
        BiFunction<Integer, Integer, Integer> addNumbers = (a, b) -> a + b;
        System.out.println(addNumbers.apply(5, 6));

        System.out.println("\n===== 2. EXPRESSION VS BLOCK BODY =====");

        // Exercise 4: Expression body
        // Create a Function<Integer, Integer> that squares a number.
        Function<Integer, Integer> squareNumber = n -> n * n;
        System.out.println(squareNumber.apply(4));

        // Exercise 5: Block body
        // Create a Function<Integer, Integer> that:
        // 1. Multiplies the input by 2.
        // 2. Adds 10.
        // 3. Returns the result.
        Function<Integer, Integer> multiplyAddNumber = n -> {
            int result = n * 2;
            result += 10;
            return result;
        };
        System.out.println(multiplyAddNumber.apply(4));

        System.out.println("\n===== 3. TYPE INFERENCE =====");

        // Exercise 6:
        // Create a Function<String, Integer> that returns
        // the length of the supplied string.
        // Do not explicitly specify the lambda parameter type.
        Function<String, Integer> stringLength = name -> name.length();
        System.out.println(stringLength.apply("Amit"));

        System.out.println("\n===== 4. EFFECTIVELY FINAL =====");

        // Exercise 7:
        // Declare an integer variable named bonus with value 5000.
        // Create a Function<Integer, Integer> that adds bonus
        // to the supplied salary.
        // Do not reassign bonus.
        int bonus = 5000;
        Function<Integer, Integer> addBonus = salary -> salary + bonus;
        System.out.println(addBonus.apply(50000));

        System.out.println("\n===== 5. ANONYMOUS CLASS VS LAMBDA =====");

        // Exercise 8:
        // Create a Runnable using an anonymous inner class.
        // Print "Running using anonymous class".
        Runnable anonymousTask = new Runnable() {
            @Override
            public void run() {
                System.out.println("Running using anonymous class");
            }
        };
        anonymousTask.run();

        // Exercise 9:
        // Create the same Runnable using a lambda.
        Runnable lambdaTask = () -> System.out.println("Running using lambda expression");
        lambdaTask.run();

        System.out.println("\n===== 6. METHOD REFERENCES =====");

        // Exercise 10: Static method reference
        // Convert a String into an Integer using Integer.parseInt().
        Function<String, Integer> parseNumber = Integer::parseInt;
        System.out.println(parseNumber.apply("5"));

        // Exercise 11: Bound instance method reference
        // Create a Consumer<String> using System.out.println().
        Consumer<String> printStr = System.out::println;
        printStr.accept("Hello Java");

        // Exercise 12: Unbound instance method reference
        // Create a Function<String, Integer> using String.length().
        Function<String, Integer> strLength = String::length;
        System.out.println(strLength.apply("Java"));

        // Exercise 13: Constructor reference
        // Create a Supplier<ArrayList<String>> using ArrayList::new.
        Supplier<ArrayList<String>> returnStringList = ArrayList::new;
        System.out.println(returnStringList.get());
    }
}
