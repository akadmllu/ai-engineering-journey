public class TypeWrapper {
    public static void main(String[] args) {

        // Demonstrating the use of Character wrapper class for primitive char type
        Character character = Character.valueOf('A');
        System.out.println("Character: " + character);

        // Converting Character wrapper class to primitive char type
        char primitiveChar = character.charValue();
        System.out.println("Primitive char: " + primitiveChar);

        // Demonstrating the use of Boolean wrapper class for primitive boolean type
        Boolean bool = Boolean.valueOf(true);
        System.out.println("Boolean: " + bool);

        // Converting Boolean wrapper class to primitive boolean type
        boolean primitiveBool = bool.booleanValue();
        System.out.println("Primitive boolean: " + primitiveBool);

        // Demonstrating the use of Integer wrapper class for primitive int type
        Integer integer = Integer.valueOf(42);
        System.out.println("Integer: " + integer);

        // Converting Integer wrapper class to primitive int type
        int primitiveInt = integer.intValue();
        System.out.println("Primitive int: " + primitiveInt);

        // Demonstrating the use of Double wrapper class for primitive double type
        Double doubleValue = Double.valueOf(3.14);
        System.out.println("Double: " + doubleValue);

        // Converting Double wrapper class to primitive double type
        double primitiveDouble = doubleValue.doubleValue();
        System.out.println("Primitive double: " + primitiveDouble);

        // Demonstrating the use of Long wrapper class for primitive long type
        Long longValue = Long.valueOf(123456789L);
        System.out.println("Long: " + longValue);

        // Converting Long wrapper class to primitive long type
        long primitiveLong = longValue.longValue();
        System.out.println("Primitive long: " + primitiveLong);

        // Demonstrating the use of Float wrapper class for primitive float type
        Float floatValue = Float.valueOf(2.71f);
        System.out.println("Float: " + floatValue);

        // Converting Float wrapper class to primitive float type
        float primitiveFloat = floatValue.floatValue();
        System.out.println("Primitive float: " + primitiveFloat);

        // Demonstrating the use of Short wrapper class for primitive short type
        Short shortValue = Short.valueOf((short) 10);
        System.out.println("Short: " + shortValue);

        // Converting Short wrapper class to primitive short type
        short primitiveShort = shortValue.shortValue();
        System.out.println("Primitive short: " + primitiveShort);

        // Demonstrating the use of Byte wrapper class for primitive byte type
        Byte byteValue = Byte.valueOf((byte) 1);
        System.out.println("Byte: " + byteValue);

        // Converting Byte wrapper class to primitive byte type
        byte primitiveByte = byteValue.byteValue();
        System.out.println("Primitive byte: " + primitiveByte);

    }
}
