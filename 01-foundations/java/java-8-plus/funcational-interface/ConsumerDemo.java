
import java.util.function.BiConsumer;
import java.util.function.Consumer;

public class ConsumerDemo {

    public static void main(String[] args) {

        // Consumer<T>: accepts one input and returns nothing (void).
        Consumer<String> printName = name -> System.out.println("Employee: " + name);

        Consumer<String> printDepartment = name -> System.out.println("Department: IT");

        Consumer<String> printEmployeeRole = name -> System.out.println("Role: Software Developer");

        // Consumer chaining using andThen().
        // The current Consumer executes first, followed by the next Consumer.
        // All chained Consumers receive the same input.
        Consumer<String> employeeDetails = printName
                .andThen(printDepartment)
                .andThen(printEmployeeRole);

        // BiConsumer<T, U>: accepts two inputs and returns nothing (void).
        BiConsumer<String, String> employeeData = (name, department) -> {
            System.out.println("Employee: " + name);
            System.out.println("Department: " + department);
        };

        employeeDetails.accept("Amit");

        System.out.println("--------------");

        employeeData.accept("Amit", "IT");
    }
}
