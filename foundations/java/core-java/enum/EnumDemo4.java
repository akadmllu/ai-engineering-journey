/**
 * Demonstrates the usage of ordinal, compareTo & equals enums in Java
 */
enum Color4 {
    RED, GREEN, BLUE;
}
public class EnumDemo4 {
    public static void main(String[] args) {
        Color4 c1 = Color4.RED;
        Color4 c2 = Color4.GREEN;
        Color4 c3 = Color4.BLUE;

        System.out.println("Color 1: " + c1);
        System.out.println("Color 2: " + c2);
        System.out.println("Color 3: " + c3);

        System.out.println();

        System.out.println("Ordinal Values:");
        System.out.println(c1 + ": " + c1.ordinal());
        System.out.println(c2 + ": " + c2.ordinal());
        System.out.println(c3 + ": " + c3.ordinal());

        System.out.println();

        System.out.println("Comparing Colors:");
        System.out.println(c1 + " compared to " + c2 + ": " + c1.compareTo(c2));
        System.out.println(c2 + " compared to " + c3 + ": " + c2.compareTo(c3));
        System.out.println(c3 + " compared to " + c1 + ": " + c3.compareTo(c1));

        System.out.println();

        System.out.println("Checking Equality:");
        System.out.println(c1.equals(Color4.RED) ? (c1 + " is equal to RED") : (c1 + " is not equal to RED"));
        System.out.println(c2.equals(Color4.GREEN) ? (c2 + " is equal to GREEN") : (c2 + " is not equal to GREEN"));
        System.out.println(c3.equals(Color4.BLUE) ? (c3 + " is equal to BLUE") : (c3 + " is not equal to BLUE"));
    }
}
