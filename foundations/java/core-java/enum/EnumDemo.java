/**
 * Demonstrates the usage of enums in Java
 */
enum Color1 {
    RED, GREEN, BLUE;
}
public class EnumDemo {
    public static void main(String[] args) {
        Color1 c1 = Color1.RED;
        Color1 c2 = Color1.GREEN;
        Color1 c3 = Color1.BLUE;

        System.out.println("Color 1: " + c1);
        System.out.println("Color 2: " + c2);
        System.out.println("Color 3: " + c3);

        System.out.println();

        if(c1 == Color1.RED) {
            System.out.println("Color 1 is RED");
        }

        Color1 option = Color1.GREEN;

        switch(option) {
            case RED:
                System.out.println("Option is RED");
                break;
            case GREEN:
                System.out.println("Option is GREEN");
                break;
            case BLUE:
                System.out.println("Option is BLUE");
                break;
        }
    }
}