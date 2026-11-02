import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.Method;

@Retention(RetentionPolicy.RUNTIME)
@interface MyAnno {
    String str();
    int val();
}

@MyAnno (str = "Annotated Class", val = 50)
public class AnnoDemo {
    @MyAnno(str = "Annotation Example", val = 100)
    public static void myMethod() {
        AnnoDemo obj = new AnnoDemo();

        // Obtain the annotation for the method and display its values
        try {
            Class<?> cls = obj.getClass();
            Method method = cls.getMethod("myMethod");

            MyAnno annotation = method.getAnnotation(MyAnno.class);
            
            System.out.println("str: " + annotation.str() + ", val: " + annotation.val());
        } catch (NoSuchMethodException e) {
            e.printStackTrace();
        }
    }

    @MyAnno(str = "Two Parameters", val = 200)
    public static void MyMethod(String str, int val) {
        AnnoDemo obj = new AnnoDemo();

        // Obtain the annotation for the method and display its values
        try {
            Class<?> cls = obj.getClass();
            Method method = cls.getMethod("MyMethod", String.class, int.class);

            MyAnno annotation = method.getAnnotation(MyAnno.class);
            
            System.out.println("str: " + annotation.str() + ", val: " + annotation.val());
        } catch (NoSuchMethodException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        myMethod();
        MyMethod("Hello", 123);
        
    }
}