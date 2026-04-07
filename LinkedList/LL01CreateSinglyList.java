package LinkedList;

/**
 * Generic Singly Linked List implementation
 * Supports insertion at front, end, and after a specific key element
 * @param <T> Generic type for data stored in list nodes
 */
class LL01CreateList<T> {
    // Head node (dummy node pointing to actual first element)
    Node head;

    class Node {
        T data;      // Generic data element
        Node next;   // Reference to next node

        //Default constructor - creates empty node
        public Node() {
            data = null;
            next = null;
        }
        
        /**
         * Constructor with data
         * @param d Data to store in this node
         */
        public Node(T d) {
            data = d;
            next = null;
        }
    }
    
    //Constructor initializes the linked list with a dummy head node
    LL01CreateList(){
        head = new Node();
    }
    
    /**
     * Inserts a new element at the front of the linked list
     * @param data Element to insert
     */
    public void insertFront(T data){
        Node newNode = new Node(data);
        newNode.next = this.head.next;  // Link new node to current first element
        this.head.next = newNode;       // Make new node the first element
    }
    
    /**
     * Inserts a new element at the end of the linked list
     * @param data Element to insert
     */
    public void insertEnd(T data){
        Node newNode = new Node(data);
        newNode.next = null;
        Node temp = this.head;
        // Traverse to the last node
        while(temp.next != null){
            temp = temp.next;
        }
        temp.next = newNode;  // Attach new node to the end
    }
    
    /**
     * Inserts a new element after a node containing a specific key value
     * @param data Element to insert
     * @param key Value to search for in the list
     */
    public void insertKey(T data, T key){
        Node newNode = new Node(data);
        newNode.next = null;
        Node temp = this.head;
        boolean status = false;
        // Search for node with key value
        while(temp != null){
            if(temp.data == key) {
                status = true;
                break;
            }
            temp = temp.next;
        }
        // Insert after the found node
        if(status) {
            newNode.next = temp.next;
            temp.next = newNode;
        }
    }
    
    public void printList(){
        Node currNode = this.head.next;  // Start from first actual element
        System.out.print("LinkedList: ");
        // Traverse and print all elements
        while(currNode != null) {
            System.out.print(currNode.data + " ");
            currNode = currNode.next;
        }
        System.out.println();
    }

    public T deleteFront() {
        T x = null;
        Node temp = this.head.next; // First actual node
        if(temp != null) {
            x = temp.data;
            this.head.next = temp.next; // Changed head
            // Display the message
            System.out.println("Element deleted");
        }
        return x;
    }

    public T deleteEnd () {
        T x = null;
        Node temp = this.head.next, prev = null;
        if (temp != null) { // If the list is not empty
            while(temp.next != null) { // Move to the end node
                prev = temp;
                temp = temp.next;
            }
            x = temp.data;
            prev.next = null;
        }
        return x;
    }

    // Defining the method to delete a node from any position
    public void deleteKey(T key){
        Node temp = this.head.next, prev = null;
        while(temp != null) {
                if(temp.data== key) {
                prev.next = temp.next;
                // Display the message
                System.out.println(key+ " deleted from the list");
                break;
            }
            else {
                prev = temp;
                temp = temp.next;
            }
        }
    }

    public Node remove(Node n){
        Node current = n;
        Node next = n.next;
        Node prev = null;
        while (current != null){
            next = current.next;
            current.next = prev;
            prev = current;
            current = next;
        }
        this.head.next = prev;
        return next;
    }
    public void reverse() {
        Node currNode = this.head.next;
        System.out.print("Reversed List : ");
        remove(currNode);
    }
}

public class LL01CreateSinglyList {
    // Main method - demonstrates all insertion operations on the linked list
    public static void main(String[] args) {
        // Create integer linked list
        LL01CreateList<Integer> list = new LL01CreateList<>();
        
        // Insert elements at end: 10, 20, 30
        list.insertEnd(10);
        list.insertEnd(20);
        list.insertEnd(30);
        
        // Insert element at front
        list.insertFront(1);
        list.insertFront(2);
        list.insertFront(3);
        list.insertFront(4);
        list.insertFront(5);
        
        // Insert 25 after the node containing 20
        list.insertKey(25, 20);
        
        // Display the final list
        list.printList();

        // Delete front element and display the list
        list.deleteFront();
        list.printList();
        // Delete end element and display the list
        list.deleteEnd();
        list.printList();
        // Delete element with key 1 and display the list
        list.deleteKey(1);
        list.printList();

        // Reverse the list and display it
        list.reverse();
        list.printList();
    }
}