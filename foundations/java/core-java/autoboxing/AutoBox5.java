//Autoboxing and Unboxing a Boolean and Character.
public class AutoBox5 {
    public static void main(String[] args) {
        // Auto-boxing of boolean to Boolean
        Boolean bOb = true;

        // Auto-boxing of char to Character
        Character cOb = 'A';

        System.out.println("Value of bOb: " + bOb);
        System.out.println("Value of cOb: " + cOb);

        // The following automatically unboxes bOb to a boolean and cOb to a char.
        if (bOb) {
            System.out.println("bOb is true");
        }

        if (cOb == 'A') {
            System.out.println("cOb is A");
        }
    }
    
}
