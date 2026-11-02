/**
 * Demonstrates the usage of valueOf & values() methods with enums in Java
 */
enum Color2 {
    RED, GREEN, BLUE;
}
public class EnumDemo2 {
    public static void main(String[] args) {
        Color2 c1 = Color2.valueOf("RED");
        System.out.println("Color 1: " + c1);

        System.out.println("All Colors:");
        for(Color2 c : Color2.values()){
            System.out.println(c);
        }
    }
}