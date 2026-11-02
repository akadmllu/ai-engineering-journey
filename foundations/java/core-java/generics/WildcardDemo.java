class Stats2<T extends Number> {
    T[] nums; // array of Number or subclass of Number

    // Pass the constructor a reference to an array of type T.
    Stats2(T[] o) {
        nums = o;
    }

    // Return type double in all cases.
    double average() {
        double sum = 0.0;

        for (int i = 0; i < nums.length; i++)
            sum += nums[i].doubleValue();

        return sum / nums.length;
    }

    // Determine if the average of this object is the same as the average of ob.
    boolean sameAvg(Stats2<?> ob) {
        if (average() == ob.average())
            return true;

        return false;
    }

}
public class WildcardDemo {
    public static void main(String[] args) {
        Integer[] iNums = {1, 2, 3, 4, 5};
        Stats2<Integer> iob = new Stats2<Integer>(iNums);
        double v = iob.average();
        System.out.println("iob average is " + v);

        Double[] dNums = {1.0, 2.0, 3.0, 4.0, 5.0};
        Stats2<Double> dob = new Stats2<Double>(dNums);
        double w = dob.average();
        System.out.println("dob average is " + w);

        // Determine if iob and dob have the same average.
        boolean b = iob.sameAvg(dob);
        System.out.println("Averages are the same: " + b);
    }
}
