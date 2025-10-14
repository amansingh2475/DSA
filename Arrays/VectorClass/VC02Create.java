package Arrays.VectorClass;
import java.util.*;
public class VC02Create {
    public static void main(String[] args) {
        // initial size is 3, increment is 2
        Vector<Object> v=new Vector<>(3,2);
        System.out.println("Initial size: "+v.size());
        System.out.println("Initial capacity: "+v.capacity());
        v.addElement(1);
        v.addElement(2);
        v.addElement(3);
        v.addElement(4);
        System.out.println("Capacity after addition: "+v.capacity());

        v.addElement(5.45);
        v.addElement(6.08);
        v.addElement(7);
        System.out.println("Current capacity: " + v.capacity());
        v.addElement(8.0);

        System.out.println("First element: "+(Integer)v.firstElement());
        System.out.println("Last element: "+(Double)v.lastElement());

        if(v.contains(3))
            System.out.println("Vector contains 3.");
        
        // enumerate the elements in the vector.
        Enumeration<Object> vEnum=v.elements();
        System.out.println("\nElements in vector:");
        while(vEnum.hasMoreElements())
            System.out.print(vEnum.nextElement()+" ");
        
    }
}
