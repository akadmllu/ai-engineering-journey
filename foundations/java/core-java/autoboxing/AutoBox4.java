public class AutoBox4 {
    public static void main(String[] args) {
        // Auto-boxing of int to Integer
        Integer iOb = 100;

        // Auto-boxing of double to Double
        Double dOb = 98.6;

        // The following automatically unboxes iOb to an int, promotes it to double,
        // adds it to dOb, and then re-boxes the result back to a Double object.
        dOb = dOb + iOb;
        System.out.println("dOb after addition: " + dOb);
    }
}
