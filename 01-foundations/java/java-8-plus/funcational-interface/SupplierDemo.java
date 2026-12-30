
import java.util.function.Supplier;

public class SupplierDemo {

    public static void main(String[] args) {

        // Supplier<T>: accepts no input and supplies a value of type T.
        // Its abstract method is get().

        Supplier<String> defaultEmployeeName = () -> "Unknown Employee";

        Supplier<Integer> employeeId = () -> 1001;

        System.out.println(defaultEmployeeName.get());
        System.out.println(employeeId.get());

        // Supplier executes its body whenever get() is called.
        // It does not automatically cache the generated value.

        Supplier<String> generateMessage = () -> {
            System.out.println("Generating value...");
            return "Welcome Employee";
        };

        System.out.println(generateMessage.get());
        System.out.println(generateMessage.get());
    }
}
