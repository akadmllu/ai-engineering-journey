//Error in unboxing when the value is out of range for the target type
public class UnboxingError {
    public static void main(String[] args) {
        Integer iOb = 1000; // Auto-boxing of int to Integer

        int i = iOb.byteValue(); // Unboxing to int

        //Does not throw an exception, but the value is truncated to fit into a byte
        System.out.println("Value of iOb: " + iOb);
        System.out.println("Value of i: " + i);
    }
}
