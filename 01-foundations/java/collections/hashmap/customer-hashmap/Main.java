public class Main {
    public static void main(String[] args) {
        MyHashMap<Integer, String> map = new MyHashMap<>();

        // map.testHash(1);
        // map.testHash(17);
        // map.testHash(2);
        // map.testHash(null);

        map.put(1, "Amit");
        map.put(17, "Rahul");
        map.put(33, "John");

        map.put(17, "Updated Rahul");
        map.put(33, "Updated John");

        map.put(null, "Null Key");
        map.put(null, "Updated Null Key");

        System.out.println();

        System.out.println(map.get(1)); // Amit
        System.out.println(map.get(17)); // Updated Rahul
        System.out.println(map.get(33)); // Updated John
        System.out.println(map.get(99)); // null
        System.out.println(map.get(null)); // Updated Null Key
        System.out.println(map.size);
    }
}
