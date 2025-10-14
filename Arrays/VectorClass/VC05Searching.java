package Arrays.VectorClass;

import java.util.Vector;

public class VC05Searching {
    public static void main(String[] args) {
        Vector<Object> vec = new Vector<>();
        vec.add(10);
        vec.add(20);
        vec.add("JAVA");
        vec.add(40);

        if(vec.contains("JAVA")) {
            System.out.println("Element found");
        } else {
            System.out.println("Element not found");
        }
    }
}
