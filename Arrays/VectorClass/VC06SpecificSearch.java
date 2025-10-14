package Arrays.VectorClass;

import java.util.Vector;
public class VC06SpecificSearch {
    public static void main(String[] args) {
        Vector<Object> vec = new Vector<>();
        vec.add(1);
        vec.add("Apple");
        vec.add("Banana");
        vec.add("Cherry");
        vec.add("Date");
        vec.add(6.5);

        System.out.println("Element at index 2: " + vec.get(2));
        System.out.println("Last occurrence of 'Apple': " + vec.lastIndexOf("Apple"));
    }
}