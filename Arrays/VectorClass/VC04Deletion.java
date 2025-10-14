package Arrays.VectorClass;

import java.util.Vector;

public class VC04Deletion {
    public static void main(String[] args) {
        Vector<Object> v = new Vector<>();
        v.add("Hello");
        v.add(100);
        v.add(15.5);
        v.add(200);
        v.add("World");
        v.add(300);
        System.out.println("Original Vector: " + v);
        // Deleting element by index
        v.remove(1);
        System.out.println("After Deletion by index 1: " + v);
        // Deleting element by value
        v.remove((Object)15.5);
        System.out.println("After Deletion of value 15.5: " + v);

        //Removing common elements from two vectors
        Vector<Object> v2 = new Vector<>();
        v2.add(200);
        v2.add("Hello");
        System.out.println("Second Vector: " + v2);
        v.retainAll(v2); //In case of removing common elements use removeAll() method
        System.out.println("After Removing common elements: " + v);

        // Removing all elements from the vector
        v.clear();
        System.out.println("After Clearing: " + v);
    }
}
