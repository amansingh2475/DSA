package Arrays.VectorClass;

public class VC07Replacement {
    public static void main(String[] args) {
        java.util.Vector<Object> vec = new java.util.Vector<>();
        vec.add(1);
        vec.add("Apple");
        vec.add("Banana");
        vec.add("Cherry");
        vec.add("Date");
        vec.add(6.5);

        System.out.println("Original Vector: " + vec);
        vec.setElementAt(5, 0);
        vec.set(1, "Mango"); // Replacing element at index 1
        System.out.println("After Replacement: " + vec);
    }
}
