import java.util.ArrayList;

public class ArrayListBasics {
    public static void main(String[] args) {
        //Create ArrayList with initial capacity of 3
        ArrayList<String> employees = new ArrayList<>(3);

        employees.add("Amit");
        employees.add("Rahul");
        employees.add("Priya");
        employees.add("Ram");
        employees.add("Ravi");

        System.out.println("Employees: " + employees);
        System.out.println("Size: " + employees.size());
        
        employees.add("Sneha");

        System.out.println("Employees after adding Sneha: " + employees);
        System.out.println("Size after adding Sneha: " + employees.size());

        employees.remove("Rahul");

        System.out.println("Employees after removing Rahul: " + employees);
        System.out.println("Size after removing Rahul: " + employees.size());

        employees.remove(1);

        System.out.println("Employees after removing index 1: " + employees);
        System.out.println("Size after removing index 1: " + employees.size());
    }
}
