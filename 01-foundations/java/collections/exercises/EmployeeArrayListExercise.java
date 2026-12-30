import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

class Employee {
    int id;
    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        EmployeeDemo other = (EmployeeDemo) obj;
        if (id != other.id)
            return false;
        return true;
    }

    String name;
    String department;
    double salary;
    
    public Employee(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }
    
    @Override
    public String toString() {
        return "Employee [id=" + id + ", name=" + name + ", department=" + department + ", salary=" + salary + "]";
    }
    
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }
}

public class EmployeeArrayListExercise {
    public static void main(String[] args) {
        List<EmployeeDemo> employees = new ArrayList<>();

        employees.add(new EmployeeDemo(1, "John Doe", "IT", 75000));
        employees.add(new EmployeeDemo(2, "Jane Smith", "Marketing", 65000));
        employees.add(new EmployeeDemo(3, "Alice Johnson", "Sales", 70000));
        employees.add(new EmployeeDemo(4, "Bob Brown", "IT", 80000));
        employees.add(new EmployeeDemo(5, "Charlie Davis", "HR", 60000));
        employees.add(new EmployeeDemo(6, "Diana Evans", "Finance", 72000));
        employees.add(new EmployeeDemo(7, "Frank Green", "IT", 78000));
        employees.add(new EmployeeDemo(8, "Grace Harris", "Marketing", 67000));

        System.out.println("Employees in IT department:");
        employees.stream().filter(e -> e.getDepartment().equals("IT"))
                .forEach(System.out::println);

        System.out.println("\nEmployees with salary less than 70000:");
        employees.stream().filter(e -> e.getSalary() < 70000)
                .forEach(System.out::println);

        System.out.println("\nEmployees sorted by salary (descending):");
        employees.stream().sorted(Comparator.comparingDouble(EmployeeDemo::getSalary).reversed())
                .forEach(System.out::println);

        System.out.println("\nHighest salary employee:");
        employees.stream().max(Comparator.comparingDouble(EmployeeDemo::getSalary))
                .ifPresent(System.out::println);

        System.out.println("\nEmployees after removing those with salary less than 60000:");
        employees.removeIf(e -> e.getSalary() < 60000);
        employees.forEach(System.out::println);
    }
}
    