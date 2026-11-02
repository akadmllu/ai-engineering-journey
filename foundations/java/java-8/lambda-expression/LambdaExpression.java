import java.util.function.ToIntFunction;

public class LambdaExpression {
    public static void main(String[] args) {
        Runnable runnable = () -> {
            System.out.println("Hello from a lambda expression!");
        };
        runnable.run();

        ToIntFunction<String> lengthFunction = str ->  str.length();
        int length = lengthFunction.applyAsInt("Amit");
        System.out.println("Length of the string: " + length);
    }
}
