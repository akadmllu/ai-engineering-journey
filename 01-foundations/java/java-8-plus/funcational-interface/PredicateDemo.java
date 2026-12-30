
import java.util.function.BiPredicate;
import java.util.function.Predicate;

public class PredicateDemo {

    public static void main(String[] args) {

        // Predicate<T>: accepts one input and returns a boolean.

        Predicate<Integer> isEven = n -> n % 2 == 0;

        Predicate<Integer> isGreaterThan10 = n -> n > 10;

        // Predicate chaining

        // and(): both conditions must be true.
        Predicate<Integer> andResult = isEven.and(isGreaterThan10);

        // or(): at least one condition must be true.
        Predicate<Integer> orResult = isEven.or(isGreaterThan10);

        // negate(): reverses the result of the original Predicate.
        Predicate<Integer> isOdd = isEven.negate();

        // BiPredicate<T, U>: accepts two inputs and returns a boolean.
        BiPredicate<Integer, Integer> isFirstGreaterThanSecond = (a, b) -> a > b;

        // Testing AND condition
        System.out.println(andResult.test(12)); // true
        System.out.println(andResult.test(8)); // false
        System.out.println(andResult.test(5)); // false

        // Testing OR condition
        System.out.println(orResult.test(12)); // true
        System.out.println(orResult.test(8)); // true
        System.out.println(orResult.test(5)); // false

        // Testing negate()
        System.out.println(isOdd.test(8)); // false
        System.out.println(isOdd.test(5)); // true

        // Testing BiPredicate
        System.out.println(isFirstGreaterThanSecond.test(5, 10)); // false
    }
}
