import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.Method;

@Retention (RetentionPolicy.RUNTIME)
@interface MyAnno4 {
    String value();
}

public class AnnoDemo4 {
    @MyAnno4("Hello, World!")
    public static void myMethod() {
        AnnoDemo4 obj = new AnnoDemo4();

        // Obtain the annotation for the method and display its values
        try {
            Class<?> cls = obj.getClass();
            Method method = cls.getMethod("myMethod");

            MyAnno4 annotation = method.getAnnotation(MyAnno4.class);
            
            System.out.println("value: " + annotation.value());
        } catch (NoSuchMethodException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        myMethod();
    }
}
