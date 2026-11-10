import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

public class CollectionBasics {
    public static void main(String[] args) {
        
        // 1. List - allows duplicates
        List<String> employees = new ArrayList<>();
        employees.add("Amit");
        employees.add("Rahul");
        employees.add("Priya");
        employees.add("Amit"); // Duplicate entry

        System.out.println("Employees List: " + employees);

        // 2. Set - store unique elements
        Set<String> uniqueEmployees = new HashSet<>();
        uniqueEmployees.add("Amit");
        uniqueEmployees.add("Rahul");
        uniqueEmployees.add("Priya");
        uniqueEmployees.add("Amit"); // Duplicate entry, will not be added

        System.out.println("Unique Employees Set: " + uniqueEmployees);

        // 3. Queue - process elements in FIFO order
        Queue<String> tasks = new LinkedList<>();
        tasks.add("Task1");
        tasks.add("Task2");
        tasks.add("Task3");

        System.out.println("Tasks Queue: " + tasks);
        System.out.println("Processed: " + tasks.poll()); // Removes and returns the head of the queue
        System.out.println("Remaining Tasks: " + tasks);

        // 4. Map - store key-values pairs
        Map<Integer, String> employeeMap = new HashMap<>();
        employeeMap.put(101, "Amit");
        employeeMap.put(102, "Rahul");
        employeeMap.put(103, "Priya");

        System.out.println("Employee Map: " + employeeMap);

        System.out.println("Employee with ID 102: " + employeeMap.get(102)); // Retrieve value by key
    }
}
