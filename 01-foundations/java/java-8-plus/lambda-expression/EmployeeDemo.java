import java.util.Arrays;
import java.util.List;
import java.util.function.ToIntFunction;

interface EmployeeInterface {
    int getSalary();
}

public class EmployeeDemo {
    public static void main(String[] args) {
        EmployeeInterface employee = new EmployeeInterface() {
            @Override
            public int getSalary() {
                return 50000;
            }
        };
        EmployeeInterface employee2 = () -> {
            System.out.println("Hello from a lambda expression!");
            return 60000;
        };

        System.out.println("Employee 1 Salary: " + employee.getSalary());
        System.out.println("Employee 2 Salary: " + employee2.getSalary());

        List<String> names = Arrays.asList("Alice", "Bob", "Charlie");

        names.forEach(EmployeeDemo::print);

        Runnable runnable = () -> System.out.println("Hello from a lambda expression!");
        runnable.run();

        ToIntFunction<String> lengthFunction = str ->  str.length();
        int length = lengthFunction.applyAsInt("Amit");
        
        System.out.println("Length of the string: " + length);
    }

    public static void print(String name) {
        System.out.println(name);
    }
}