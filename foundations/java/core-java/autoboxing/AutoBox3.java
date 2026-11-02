public class AutoBox3 {
    public static void main(String[] args) {
        Integer iOb, iOb2;
        int i;

        iOb = 100; // Auto-boxing of int to Integer
        System.out.println("Original value of iOb: " + iOb);

        //The following automatically unboxes iOb to an int, increments it, and then re-boxes it back to an Integer object.
        iOb++;
        System.out.println("Value of iOb after increment: " + iOb);

        // The following automatically unboxes iOb to an int, divides it by 3, and then re-boxes it back to an Integer object.
        iOb2 = iOb + ( iOb / 3);
        System.out.println("Value of iOb2: " + iOb2);

        // The following automatically unboxes iOb to an int, divides it by 3, and then re-boxes it back to an Integer object.
        i = iOb + ( iOb / 3); 
        System.out.println("Value of i: " + i);
    }
}
