package Arrays.VectorClass;

import java.util.Vector;
public class VC11VectorString {
    public static void main(String[] args) {
        Vector<Object> v = new Vector<>();
        v.add("Hello");
        v.add(42);
        v.add(3.14);
        v.add(true);
        v.add('A');

        System.out.println("String equivalent of vector:"+v.toString());
    }
}
