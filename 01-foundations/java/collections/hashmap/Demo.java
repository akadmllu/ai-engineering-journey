import java.util.HashMap;
import java.util.Map;

public class Demo {
    public static void main(String[] args) {
        String str = "Amit";
        int hashCode = str.hashCode();
        System.out.println("Hash code of string \"" + str + "\" is: " + hashCode);

        int index = (16 - 1) & hashCode; // Assuming a hash table size of 16
        System.out.println("Index in hash table for string \"" + str + "\" is: " + index);

        HashMap<Integer, String> map = new HashMap<>();

        map.put(10, "Amit");
        map.put(20, "Rahul");
        map.put(30, "John");
        map.put(40, "Priya");

        System.out.println("Map" + map);
    }
}