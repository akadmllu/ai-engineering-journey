import java.util.HashMap;
import java.util.Map;

public class EmployeeHashMapExercise {
    public static void main(String[] args) {
        Map<Integer, EmployeeDemo> employeeMap = new HashMap<>();

        employeeMap.put(1, new EmployeeDemo(1, "Alice Smith", "HR", 60000));
        employeeMap.put(2, new EmployeeDemo(2, "Bob Johnson", "IT", 75000));
        employeeMap.put(3, new EmployeeDemo(3, "Charlie Brown", "Finance", 70000));
        employeeMap.put(4, new EmployeeDemo(4, "David Wilson", "IT", 80000));
        employeeMap.put(5, new EmployeeDemo(5, "Eve Davis", "Marketing", 65000));
        employeeMap.put(6, new EmployeeDemo(6, "Frank Miller", "Finance", 72000));
        employeeMap.put(7, new EmployeeDemo(7, "Grace Lee", "HR", 68000));
        employeeMap.put(8, new EmployeeDemo(8, "Hannah Taylor", "IT", 78000));

        System.out.println("Employee with ID 1: " + employeeMap.get(1));


        employeeMap.computeIfPresent(1, (id, employee) -> { employee.setSalary(employee.getSalary() + 5000); return employee; });
        System.out.println("\nEmployee with updated salary: " + employeeMap.get(1));

        System.out.println("\nEmployees with ID 5 exist: " + employeeMap.containsKey(5));

        System.out.println("\nEmployees Details:");
        employeeMap.entrySet().forEach(System.out::println);

        employeeMap.put(1, new EmployeeDemo(1, "James Smith", "HR", 69000));

        System.out.println("\nEmployees after updating ID 1:");
        employeeMap.entrySet().forEach(System.out::println);
    }
}
