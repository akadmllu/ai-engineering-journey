class Stats<T extends Number> {
    T[] nums; // array of Number or subclass

    // Pass the constructor a reference to an array of type T.
    Stats(T[] o) {
        nums = o;
    }

    // Return type double in all cases.
    double average() {
        double sum = 0.0;

        for (int i = 0; i < nums.length; i++)
            sum += nums[i].doubleValue();

        return sum / nums.length;
    }
}
public class BoundsDemo {
    public static void main(String[] args) {
        Integer[] iNums = {1, 2, 3, 4, 5};
        Stats<Integer> iob = new Stats<Integer>(iNums);
        double v = iob.average();
        System.out.println("iob average is " + v);

        Double[] dNums = {1.1, 2.2, 3.3, 4.4, 5.5};
        Stats<Double> dob = new Stats<Double>(dNums);
        double w = dob.average();
        System.out.println("dob average is " + w);

        // This won't compile because String is not a subclass of Number.
        // String[] strNums = {"1", "2", "3", "4", "5"};
        // Stats<String> strob = new Stats<String>(strNums);
    }
}
