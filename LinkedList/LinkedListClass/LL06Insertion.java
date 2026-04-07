package LinkedList.LinkedListClass;

import java.util.*;

public class LL06Insertion {
    public static void main(String[] args) {
        LinkedList<String>ll = new LinkedList<String>();
        // Adding elements to the linked list using a number of add methods
        ll.add("Mumbai"); // Add an initial item
        ll.add("Chennai"); // Add another item
        ll.addLast("Kolkata"); // Add an item at the end of the list
        ll.addFirst("Delhi"); // Add an item at the beginning of the list
        ll.add(2, "Bangalore"); // Add an item at a specific position
        ll.add("Guwahati"); // Add an item at the end of the list
        ll.add("Hyderabad");
        // Printing the list using an iterator
        Iterator<String>itr=ll.iterator();
        while(itr.hasNext()){
            System.out.println(itr.next());
        }
        // Alternatively:
        System.out.println("Linked list : "+ ll); // Simple printing
    }
}
