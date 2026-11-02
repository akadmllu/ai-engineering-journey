/**
 * Demonstrates the usage of instance variable, method & constructor enums in Java
 */
enum Color3 {
    RED(0xFF0000), GREEN(0x00FF00), BLUE(0x0000FF);

    private int rgbValue;

    Color3(int rgbValue) {
        this.rgbValue = rgbValue;
    }

    int getRgbValue() {
        return rgbValue;
    }
}
public class EnumDemo3 {
    public static void main(String[] args) {
        Color3 c1 = Color3.valueOf("RED");
        System.out.println("Color 1: " + c1);
        System.out.println("RGB Value: " + c1.getRgbValue());

        System.out.println("All Colors:");
        for(Color3 c : Color3.values()){
            System.out.println(c);
            System.out.println("RGB Value: " + c.getRgbValue());
        }
    }
}
