package Arrays.VectorClass;
import java.util.Vector;
public class VC10VectorCheckEqual {
    public static void main(String[] args) {
        Vector<Object> v1 = new Vector<>();
        Vector<Object> v2 = new Vector<>();
        v1.add("Hello");
        v1.add(42);
        v1.add(3.14);

        v2.add("Hello");
        v2.add(42);
        v2.add(3.14);

        if(v1.equals(v2)) {
            System.out.println("v1 is equal to v2");
        } else {
            System.out.println("v1 is not equal to v2");
        }
    }
}
