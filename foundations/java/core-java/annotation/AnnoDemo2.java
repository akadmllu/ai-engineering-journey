import java.lang.annotation.Annotation;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.Method;

@Retention(RetentionPolicy.RUNTIME)
@interface MyAnno2 {
    String str();
    int val();
}

@Retention(RetentionPolicy.RUNTIME)
@interface What {
    String description();
}

@What (description = "This is a sample class with a custom annotation")
@MyAnno2 (str = "Annotated Class", val = 50)
public class AnnoDemo2 {
    @What (description = "This is a sample method with a custom annotation")
    @MyAnno2 (str = "Annotated Method", val = 300)
    public static void annotatedMethod() {
        AnnoDemo2 obj = new AnnoDemo2();

        // Obtain the annotation for the method and display its values
        try {
            Annotation[] annotations = obj.getClass().getAnnotations();
            for (Annotation annotation : annotations) {
                System.out.println(annotation);
            }

            System.out.println("");

            Method method = obj.getClass().getMethod("annotatedMethod");
            annotations = method.getAnnotations();
            for (Annotation annotation : annotations) {
                System.out.println(annotation);
            }
        } catch (NoSuchMethodException e) {
            e.printStackTrace();
        }
    }
    public static void main(String[] args) {
        annotatedMethod();
    }
}
