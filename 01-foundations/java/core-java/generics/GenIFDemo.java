interface MinMax<T extends Comparable<T>> {
    T min();
    T max();
}

class MyClass<T extends Comparable<T>> implements MinMax<T> {
    T[] vals;

    MyClass(T[] vals) {
        this.vals = vals;
    }

    @Override
    public T min() {
        T v = vals[0];

        for(T temp : vals) 
            if(temp.compareTo(v) < 0)
                v = temp;

        return v;
    }

    @Override
    public T max() {
        T v = vals[0];

        for(T temp : vals) 
            if(temp.compareTo(v) > 0)
                v = temp;

        return v;
    }    
}

public class GenIFDemo {
    public static void main(String[] args) {
        Integer num[] = {3, 6, 2, 8, 4};
        Character chr[] = {'b', 'r', 'p', 'w'};

        MyClass<Integer> iob = new MyClass<>(num);
        MyClass<Character> cob = new MyClass<>(chr);

        System.out.println("Max value in nums : " + iob.max());
        System.out.println("Min value in nums : " + iob.min());

        System.out.println("Max value in char : " + cob.max());
        System.out.println("Min value in char : " + cob.min());
    }
}
