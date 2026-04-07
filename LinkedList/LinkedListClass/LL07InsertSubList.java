package LinkedList.LinkedListClass;

import java.util.LinkedList;
public class LL07InsertSubList {
    public static void main(String[] args) {
        LinkedList<String> ll1 = new LinkedList<String>();
        System.out.println("Initial list of elements: "+ ll1);
        ll1.add("MP Allahabad");
        ll1.add("MP Lucknow");
        ll1.add("MP Varanasi");
        System.out.println("Initial list: " + ll1);
        // Create another linked list, say ll2
        LinkedList<String> ll2 = new LinkedList<String>();
        ll2.add("MLA Nadia");
        ll2.add("MLA Kharagpur");
        //Adding the second list (ll2) to the first list (ll1)
        ll1.addAll(ll2);
        System.out.println("After adding ll2 to ll1: " + ll1);
        // Create another linked list, say ll3
        LinkedList<String> ll3 = new LinkedList<String>();
        ll3.add("MLA Durgapur");
        ll3.add("MLA Howrah");
        //Inserrt ll3 at a specific position of ll1
        ll1.addAll(3, ll3);
        // Insert ll3 at location 3 of ll1
        System.out.println("After insetting ll3: " + ll1);
        //Do some normal insertions
        ll1.addFirst("President");
        ll1.addLast("Prime Minister");
        ll1.add("MP Chennai");
        System.out.println("The final list: " + ll1);
    }
}
