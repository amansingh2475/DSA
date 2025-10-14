package Arrays.VectorClass;

import java.util.Vector;
import java.util.ArrayList;
public class VC03Insertion {
    public static void main(String[] args) {
        Vector<Object> v = new Vector<>(4);
        v.add("Hello");
        v.add(100);
        v.add(15.5);
        v.add(200);
        System.out.println("Original Vector: " + v);

        // Inserting element at specific index
        v.add(1, "World");
        System.out.println("After Insertion at index 1: " + v);
        
        // Inserting element at the end
        v.add(v.size(), "End");
        System.out.println("After Insertion at the end: " + v);

        // Appending a set element into vector
        ArrayList<Object> list = new ArrayList<>();
        list.add("A");
        list.add("B");
        list.add("C");
        v.addAll(list);
        System.out.println("After Appending a collection: " + v);
    }
}