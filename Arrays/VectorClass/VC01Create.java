package Arrays.VectorClass;

import java.util.Vector;

public class VC01Create {
    public static void main(String[] args) {
        Vector<Object> v = new Vector<>(); // Create a vector of default size 10
        System.out.println("Initial size: " + v.size());
        System.out.println("Initial capacity: " + v.capacity());
        v.add("Hello");
        v.add(100);
        v.add(15.5);
        System.out.println("Size after addition: " + v.size());
        System.out.println("Capacity after addition: " + v.capacity());
        System.out.println("Elements in vector: " + v);
    }
}
