package Arrays.VectorClass;

import java.util.Vector;
public class VC09VectorCopy {
    public static void main(String[] args) {
        // Create a vector and add elements
        Vector<Double> v1 = new Vector<>(3);
        v1.add(1.1);
        v1.add(2.9);
        v1.add(3.5);

        // Copy the vector
        Double[] arr = new Double[3];
        v1.copyInto(arr);

        // Print the copied array
        for (Double num : arr) {
            System.out.println(num);
        }
    }
}