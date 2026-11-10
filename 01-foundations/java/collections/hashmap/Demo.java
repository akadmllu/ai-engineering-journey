public class Demo {
    public static void main(String[] args) {
        String str = "Amit";
        int hashCode = str.hashCode();
        System.out.println("Hash code of string \"" + str + "\" is: " + hashCode);

        int index = (16 - 1) & hashCode; // Assuming a hash table size of 16
        System.out.println("Index in hash table for string \"" + str + "\" is: " + index);
    }
}