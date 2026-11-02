//Auto-boxing and Auto-unboxing takes place with method parameters and return values. 
// In the following example, the method m() takes an Integer object as a parameter and returns an int value. 
// When we call m(100), the int value 100 is automatically boxed into an Integer object, 
// and when the method returns, the Integer object is automatically unboxed back to an int value.
public class AutoBox2 {
    //Takes an Integer object as a parameter and returns an int value
    static int m(Integer v) {
        return v; //Auto-unboxing takes place here. Auto-unbox to int.
    }

    public static void main(String[] args) {
        //Pass an int value to m() and assign the return value to an Integer object. 
        // Here, the argument 100 is automatically boxed into an Integer object, 
        // and the return value is automatically unboxed back to an int value.
        Integer iOb = m(100);
        System.out.println(iOb);
    }
}
