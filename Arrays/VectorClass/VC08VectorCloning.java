package Arrays.VectorClass;

import java.util.Vector;
public class VC08VectorCloning {
    public static void main(String[] args) {
        Vector<String> originalVector = new Vector<>();
        originalVector.add("Apple");
        originalVector.add("Banana");
        originalVector.add("Cherry");

        // Cloning the vector
        @SuppressWarnings("unchecked")
        Vector<String> clonedVector = (Vector<String>) originalVector.clone();

        // Displaying the contents of the cloned vector
        System.out.println("Cloned Vector: " + clonedVector);
    }
}