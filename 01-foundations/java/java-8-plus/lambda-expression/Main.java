import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Employee employee = new Employee() {
            @Override
            public int getSalary() {
                return 50000;
            }
        };
        Employee employee2 = () -> {
            System.out.println("Hello from a lambda expression!");
            return 60000;
        };

        System.out.println("Employee 1 Salary: " + employee.getSalary());
        System.out.println("Employee 2 Salary: " + employee2.getSalary());

        List<String> names = Arrays.asList("Alice", "Bob", "Charlie");

        names.forEach(Main::print);
    }

    public static void print(String name) {
        System.out.println(name);
    }
}