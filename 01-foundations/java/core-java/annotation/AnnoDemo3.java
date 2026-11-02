import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.Method;

@Retention (RetentionPolicy.RUNTIME)
@interface MyAnno3 {
    String str() default "Default String";
    int val() default 10;
}

public class AnnoDemo3 {

    @MyAnno3 
    public static void myMethod() {
        AnnoDemo3 obj = new AnnoDemo3();

        // Obtain the annotation for the method and display its values
        try {
            Class<?> cls = obj.getClass();
            Method method = cls.getMethod("myMethod");

            MyAnno3 annotation = method.getAnnotation(MyAnno3.class);
            
            System.out.println("str: " + annotation.str() + ", val: " + annotation.val());
        } catch (NoSuchMethodException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        myMethod();
    }
}
