public class AutoBox {
    public static void main(String[] args) {
        // Auto-boxing: converting primitive types to their corresponding wrapper classes
        Integer intObj = 10; // int to Integer
        Double doubleObj = 20.5; // double to Double
        Character charObj = 'A'; // char to Character

        // Auto-unboxing: converting wrapper classes back to primitive types
        int intValue = intObj; // Integer to int
        double doubleValue = doubleObj; // Double to double
        char charValue = charObj; // Character to char

        System.out.println("Auto-boxing:");
        System.out.println("Integer object: " + intObj);
        System.out.println("Double object: " + doubleObj);
        System.out.println("Character object: " + charObj);

        System.out.println("\nAuto-unboxing:");
        System.out.println("int value: " + intValue);
        System.out.println("double value: " + doubleValue);
        System.out.println("char value: " + charValue);
    }
}