class GenCons {
    private double val;

    <T extends Number> GenCons(T arg) {
        val = arg.doubleValue();
    }

    void showVal() {
        System.out.println("val: " + val);
    }
}
public class GenConsDemo {
    public static void main(String[] args) {
        GenCons iOb = new GenCons(88);
        iOb.showVal();

        GenCons dOb = new GenCons(98.6);
        dOb.showVal();

        // This won't compile because String is not a subclass of Number.
        // GenCons strOb = new GenCons("Error");
    }
}